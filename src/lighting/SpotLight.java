package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

public class SpotLight extends PointLight {

    /**
     * The direction of the spotlight.
     */
    final private Vector direction;

    public SpotLight(Color intensity, Point position, Vector direction) {
        super(intensity, position);
        this.direction = direction.normalize();
    }

    public SpotLight setKc(double kC) {
        super.setKc(kC);
        return this;
    }

    public SpotLight setKl(double kL) {
        super.setKl(kL);
        return this;
    }

    public SpotLight setKq(double kQ) {
        super.setKq(kQ);
        return this;
    }


    @Override
    public Color getIntensity(Point p) {
        return super.getIntensity(p).scale(Math.max(0, direction.dotProduct(getL(p))));
    }


}
