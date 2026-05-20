//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // Tạo đối tượng
        Shape s1 = new Rectangle(2, 3);
        Shape s2 = new Circle(1);

        // In diện tích
        System.out.println("Area of Rectangle: " + s1.area());
        System.out.println("Area of Circle: " + s2.area());
    }
}