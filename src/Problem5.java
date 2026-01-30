import java.util.Scanner;
public class Problem5 {
    public static void main(String[]args) {
        double side = 0;
        double height = 0;
        double area = 0;
        double volume =0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the side of a triangle: ");
        side = scanner.nextDouble();
        System.out.println("Enter the height of a triangle: ");
        height = scanner.nextDouble();
        area = Math.sqrt(3)/4*Math.pow(side, 2);
        System.out.println("The area of the triangle: " + area);
        volume = area*side;
        System.out.println("The volume of the triangle: " + volume);
        scanner.close();
    }
}
