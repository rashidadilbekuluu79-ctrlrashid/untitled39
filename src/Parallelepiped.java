public class Parallelepiped {
    private double length;
    private double width;
    private double height;

    public Parallelepiped() {

    }

    public Parallelepiped(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;

    }


    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double parallepipedVolumeSum() {
        double numberSum = length * width * height;
        return numberSum;
    }

    public double parllepipedSquareSum() {
        double numberSuma = 2 * (length * width + length * height + width * height);
        return numberSuma;
    }

    @Override
    public String toString() {
        return "Parallelepiped" +
                "\nlength=" + length +
                "\nwidth=" + width +
                "\nheight=" + height;
    }
}
