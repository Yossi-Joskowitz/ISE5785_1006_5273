package renderer;

import geometries.*;
import primitives.*;
import primitives.Vector;

import java.util.*;

import static primitives.Util.isZero;

/**
 * RegularGrid class represents a 3D voxel grid.
 */
public class RegularGrid {

    /**
     * VoxelIndex is a record that represents the index of a voxel in the grid.
     *
     * @param x The x-coordinate of the voxel index
     * @param y The y-coordinate of the voxel index
     * @param z The z-coordinate of the voxel index
     */
    public record VoxelIndex(int x, int y, int z) {
    }

    /**
     * The bounding box of the grid.
     */
    private final AABB bigBox;
    private final List<Intersectable> infiniteGeometries = new LinkedList<>();

    /**
     * The minimum and maximum points of the bounding box.
     */
    private final Point bigBoxMin, bigBoxMax;

    /**
     * A map that associates voxel indices with lists of intersectable geometries.
     */
    private final Map<VoxelIndex, List<Intersectable>> voxelMap = new HashMap<>();

    /**
     * The number of voxels in each dimension.
     */
    private final int nx, ny, nz;

    /**
     * The size of each voxel in the x, y, and z dimensions.
     */
    private final double voxelSizeX, voxelSizeY, voxelSizeZ;

    /**
     * A small epsilon value used for floating-point comparisons to avoid precision issues.
     */
    private static final double EPSILON = 1e-5;

    /**
     * Constructs a RegularGrid from the given geometries.
     *
     * @param geometries The geometries to build the grid from.
     * @throws IllegalArgumentException if the geometries are empty or the bounding box is null.
     */
    public RegularGrid(Geometries geometries) {
        this.bigBox = geometries.getBoundingBox();
        if (bigBox == null) throw new IllegalArgumentException("Cannot build grid from empty geometries.");
        this.bigBoxMin = bigBox.min();
        this.bigBoxMax = bigBox.max();

        var geometriesList = geometries.getGeometries();
        int cubeRoot = (int) Math.ceil(Math.cbrt(geometriesList.size() * 2));

        this.nx = this.ny = this.nz = cubeRoot;
        this.voxelSizeX = (bigBoxMax.getX() - bigBoxMin.getX()) / nx;
        this.voxelSizeY = (bigBoxMax.getY() - bigBoxMin.getY()) / ny;
        this.voxelSizeZ = (bigBoxMax.getZ() - bigBoxMin.getZ()) / nz;

        for (Intersectable geom : geometriesList) {
            AABB box = geom.getBoundingBox();
            if (box == null)
                infiniteGeometries.add(geom);
            else {
                VoxelIndex minIdx = getVoxelIndex(box.min());
                VoxelIndex maxIdx = getVoxelIndex(box.max().subtract(new Vector(EPSILON, EPSILON, EPSILON)));

                for (int x = minIdx.x; x <= maxIdx.x; x++) {
                    for (int y = minIdx.y; y <= maxIdx.y; y++) {
                        for (int z = minIdx.z; z <= maxIdx.z; z++) {
                            VoxelIndex index = new VoxelIndex(x, y, z);
                            voxelMap.computeIfAbsent(index, key -> new ArrayList<>()).add(geom);
                        }
                    }
                }
            }
        }
    }

    /**
     * Gets the voxel index for a given point in the grid.
     *
     * @param p The point to get the voxel index for.
     * @return The voxel index corresponding to the point.
     */
    private VoxelIndex getVoxelIndex(Point p) {
        int ix = (int) Math.floor((p.getX() - bigBoxMin.getX()) / voxelSizeX);
        int iy = (int) Math.floor((p.getY() - bigBoxMin.getY()) / voxelSizeY);
        int iz = (int) Math.floor((p.getZ() - bigBoxMin.getZ()) / voxelSizeZ);

        return new VoxelIndex(
                Math.max(0, Math.min(nx - 1, ix)),
                Math.max(0, Math.min(ny - 1, iy)),
                Math.max(0, Math.min(nz - 1, iz)));
    }

    /**
     * Traverses the grid with the given ray and returns a list of intersectable geometries.
     *
     * @param ray The ray to traverse through the grid.
     * @return A list of intersectable geometries that the ray intersects.
     */
    public List<Intersectable> traverse(Ray ray) {
        if (!bigBox.intersects(ray))
            return List.of();

        Point rayStart = bigBox.rayEntryPoint(ray);
        if (rayStart == null) rayStart = ray.getHead();

        VoxelIndex voxelIndex = getVoxelIndex(rayStart);
        Vector dir = ray.getDirection();

        double dx = dir.getX();
        double dy = dir.getY();
        double dz = dir.getZ();

        int stepX = isZero(dx) ? 0 : (dir.getX() > 0 ? 1 : -1);
        int stepY = isZero(dy) ? 0 : (dir.getY() > 0 ? 1 : -1);
        int stepZ = isZero(dz) ? 0 : (dir.getZ() > 0 ? 1 : -1);

        double tMaxX = nextVoxelBoundary(bigBoxMin.getX(), voxelSizeX, voxelIndex.x, rayStart.getX(), dir.getX());
        double tMaxY = nextVoxelBoundary(bigBoxMin.getY(), voxelSizeY, voxelIndex.y, rayStart.getY(), dir.getY());
        double tMaxZ = nextVoxelBoundary(bigBoxMin.getZ(), voxelSizeZ, voxelIndex.z, rayStart.getZ(), dir.getZ());

        double tDeltaX = isZero(dx) ? Double.POSITIVE_INFINITY : voxelSizeX / Math.abs(dir.getX());
        double tDeltaY = isZero(dy) ? Double.POSITIVE_INFINITY : voxelSizeY / Math.abs(dir.getY());
        double tDeltaZ = isZero(dz) ? Double.POSITIVE_INFINITY : voxelSizeZ / Math.abs(dir.getZ());

        Set<Intersectable> seen = new HashSet<>();

        int vix = voxelIndex.x, viy = voxelIndex.y, viz = voxelIndex.z;
        while (vix >= 0 && vix < nx && viy >= 0 && viy < ny && viz >= 0 && viz < nz) {
            VoxelIndex current = new VoxelIndex(vix, viy, viz);
            var voxelGeometries = voxelMap.get(current);
            if (voxelGeometries != null)
                seen.addAll(voxelGeometries);

            if (tMaxX < tMaxY) {
                if (tMaxX < tMaxZ) {
                    vix += stepX;
                    tMaxX += tDeltaX;
                } else {
                    viz += stepZ;
                    tMaxZ += tDeltaZ;
                }
            } else {
                if (tMaxY < tMaxZ) {
                    viy += stepY;
                    tMaxY += tDeltaY;
                } else {
                    viz += stepZ;
                    tMaxZ += tDeltaZ;
                }
            }
        }
        var result = new ArrayList<>(infiniteGeometries);
        result.addAll(seen);
        return result;
    }

    /**
     * Calculates the next voxel boundary based on the current position and direction of the ray.
     *
     * @param minCord    The minimum coordinate of the bounding box in the respective dimension.
     * @param voxelSize  The size of each voxel in the respective dimension.
     * @param voxelIndex The index of the current voxel in the respective dimension.
     * @param cord       The current coordinate of the ray in the respective dimension.
     * @param direction  The direction of the ray in the respective dimension.
     * @return The distance to the next voxel boundary, or Double.POSITIVE_INFINITY if the direction is zero.
     */
    private double nextVoxelBoundary(double minCord, double voxelSize, int voxelIndex, double cord, double direction) {
        return isZero(direction) ? Double.POSITIVE_INFINITY :
                (direction > 0 ? (minCord + (voxelIndex + 1) * voxelSize - cord) / direction :
                        (minCord + voxelIndex * voxelSize - cord) / direction);
    }
}
