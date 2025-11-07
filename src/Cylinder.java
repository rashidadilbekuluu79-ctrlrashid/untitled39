public class Cylinder {

    private double height;
    private double radius;

    public Cylinder() {
    }

    public Cylinder(double height, double radius) {
        this.height = height;
        this.radius = radius;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double cylinderVolumeSum() {
        double number = Math.PI * Math.pow(radius, 2) * height;
        return number;
    }

    public double cylinderSquareSum() {
        double number = 2 * Math.PI * radius * height + 2 * Math.PI * Math.pow(radius, 2);
        return number;
    }

    @Override
    public String toString() {
        return "Cylinder{" +
                "\nheight=" + height +
                "\nradius=" + radius;
    }
}
