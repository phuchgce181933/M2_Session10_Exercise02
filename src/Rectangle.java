class Rectangle extends Shape {

    // Thuộc tính
    double width;
    double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Override phương thức area()
    @Override
    public double area() {
        return width * height;
    }
}