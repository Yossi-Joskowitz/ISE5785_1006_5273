package renderer;

import geometries.*;
import primitives.*;
import primitives.Vector;

import java.util.*;

import static primitives.Util.isZero;

public class RegularGrid {

    public record VoxelIndex(int x, int y, int z) {
    }

    private final AABB bounds;
    private final Map<VoxelIndex, List<Intersectable>> voxelMap;
    private final int nx, ny, nz;
    private final double voxelSizeX, voxelSizeY, voxelSizeZ;

    public RegularGrid(Geometries geometries) {
        this.bounds = geometries.setBoundingBox();
        if (bounds == null) {
            throw new IllegalArgumentException("Cannot build grid from empty geometries.");
        }

        Point min = bounds.getMin();
        Point max = bounds.getMax();

        double dx = max.getX() - min.getX();
        double dy = max.getY() - min.getY();
        double dz = max.getZ() - min.getZ();
        double volume = dx * dy * dz;

        List<Intersectable> geometriesList = geometries.getGeometries();
        double cubeRoot = Math.cbrt((double) geometriesList.size() * 2 / volume);

        this.nx = Math.max(1, (int) (dx * cubeRoot));
        this.ny = Math.max(1, (int) (dy * cubeRoot));
        this.nz = Math.max(1, (int) (dz * cubeRoot));

        voxelSizeX = dx / nx;
        voxelSizeY = dy / ny;
        voxelSizeZ = dz / nz;

        voxelMap = new HashMap<>();

        for (Intersectable geom : geometriesList) {
            AABB box = geom.getBoundingBox();
            if (box == null) continue;

            int[] minIdx = getVoxelIndex(box.getMin());
            int[] maxIdx = getVoxelIndex(box.getMax());

            for (int x = Math.max(minIdx[0], 0); x <= Math.min(maxIdx[0], nx - 1); x++) {
                for (int y = Math.max(minIdx[1], 0); y <= Math.min(maxIdx[1], ny - 1); y++) {
                    for (int z = Math.max(minIdx[2], 0); z <= Math.min(maxIdx[2], nz - 1); z++) {
                        VoxelIndex index = new VoxelIndex(x, y, z);
                        voxelMap.computeIfAbsent(index, key -> new ArrayList<>()).add(geom);
                    }
                }
            }
        }
    }

    private int[] getVoxelIndex(Point p) {
        Point min = bounds.getMin();
        int ix = (int) ((p.getX() - min.getX()) / voxelSizeX);
        int iy = (int) ((p.getY() - min.getY()) / voxelSizeY);
        int iz = (int) ((p.getZ() - min.getZ()) / voxelSizeZ);
        return new int[]{
                Math.max(0, Math.min(nx - 1, ix)),
                Math.max(0, Math.min(ny - 1, iy)),
                Math.max(0, Math.min(nz - 1, iz))
        };
    }

    public List<Intersectable> traverse(Ray ray) {
        List<Intersectable> result = new ArrayList<>();
        Set<Intersectable> seen = new HashSet<>();

        if (!bounds.intersects(ray)) {
            return result;
        }

        Point rayStart = rayEntryPoint(ray);
        if (rayStart == null) return result;

        int[] voxelIndex = getVoxelIndex(rayStart);
        Vector dir = ray.getDirection();

        double dx = dir.getX();
        double dy = dir.getY();
        double dz = dir.getZ();

        int stepX = isZero(dx) ? 0 : (dir.getX() > 0 ? 1 : -1);
        int stepY = isZero(dy) ? 0 : (dir.getY() > 0 ? 1 : -1);
        int stepZ = isZero(dz) ? 0 : (dir.getZ() > 0 ? 1 : -1);

        double tMaxX = nextVoxelBoundary(bounds.getMin().getX(), voxelSizeX, voxelIndex[0], rayStart.getX(), dir.getX());
        double tMaxY = nextVoxelBoundary(bounds.getMin().getY(), voxelSizeY, voxelIndex[1], rayStart.getY(), dir.getY());
        double tMaxZ = nextVoxelBoundary(bounds.getMin().getZ(), voxelSizeZ, voxelIndex[2], rayStart.getZ(), dir.getZ());

        double tDeltaX = isZero(dx) ? Double.POSITIVE_INFINITY : voxelSizeX / Math.abs(dir.getX());
        double tDeltaY = isZero(dy) ? Double.POSITIVE_INFINITY : voxelSizeY / Math.abs(dir.getY());
        double tDeltaZ = isZero(dz) ? Double.POSITIVE_INFINITY : voxelSizeZ / Math.abs(dir.getZ());

        int x = voxelIndex[0], y = voxelIndex[1], z = voxelIndex[2];

        while (x >= 0 && x < nx && y >= 0 && y < ny && z >= 0 && z < nz) {
            VoxelIndex current = new VoxelIndex(x, y, z);
            List<Intersectable> voxelGeometries = voxelMap.get(current);
            if (voxelGeometries != null) {
                for (Intersectable geom : voxelGeometries) {
                    if (seen.add(geom)) {
                        result.add(geom);
                    }
                }
            }

            if (tMaxX < tMaxY) {
                if (tMaxX < tMaxZ) {
                    x += stepX;
                    tMaxX += tDeltaX;
                } else {
                    z += stepZ;
                    tMaxZ += tDeltaZ;
                }
            } else {
                if (tMaxY < tMaxZ) {
                    y += stepY;
                    tMaxY += tDeltaY;
                } else {
                    z += stepZ;
                    tMaxZ += tDeltaZ;
                }
            }
        }

        return result;
    }

    private double nextVoxelBoundary(double minCoord, double voxelSize, int voxelIndex, double coord, double direction) {
        if (direction > 0) {
            double boundary = minCoord + (voxelIndex + 1) * voxelSize;
            return (boundary - coord) / direction;
        } else if (direction < 0) {
            double boundary = minCoord + voxelIndex * voxelSize;
            return (boundary - coord) / direction;
        } else {
            return Double.POSITIVE_INFINITY;
        }
    }

    private Point rayEntryPoint(Ray ray) {
        double tMin = Double.NEGATIVE_INFINITY;
        double tMax = Double.POSITIVE_INFINITY;

        Point origin = ray.getHead();
        Vector dir = ray.getDirection();

        for (int axis = 0; axis < 3; axis++) {
            double o, d, min, max;

            switch (axis) {
                case 0 -> {
                    o = origin.getX();
                    d = dir.getX();
                    min = bounds.getMin().getX();
                    max = bounds.getMax().getX();
                }
                case 1 -> {
                    o = origin.getY();
                    d = dir.getY();
                    min = bounds.getMin().getY();
                    max = bounds.getMax().getY();
                }
                case 2 -> {
                    o = origin.getZ();
                    d = dir.getZ();
                    min = bounds.getMin().getZ();
                    max = bounds.getMax().getZ();
                }
                default -> throw new IllegalArgumentException("Invalid axis: " + axis);
            }

            if (Util.isZero(d)) {
                if (o < min || o > max)
                    return null;
            } else {
                double t1 = (min - o) / d;
                double t2 = (max - o) / d;
                if (t1 > t2) {
                    double temp = t1;
                    t1 = t2;
                    t2 = temp;
                }
                tMin = Math.max(tMin, t1);
                tMax = Math.min(tMax, t2);
                if (tMin > tMax) return null;
            }
        }

        return ray.getPoint(tMin);
    }
}
