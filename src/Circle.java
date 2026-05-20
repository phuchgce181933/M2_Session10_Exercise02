class Circle extends Shape {

    // Thuộc tính
    double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Override phương thức area()
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}