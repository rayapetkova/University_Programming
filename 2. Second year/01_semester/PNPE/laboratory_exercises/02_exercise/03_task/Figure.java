public class Figure {
    public double width;
    public double height;

    public Figure(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double rectangleArea() {
        return width * height;
    }

    public double squareArea() {
        return width * width;
    }
}
