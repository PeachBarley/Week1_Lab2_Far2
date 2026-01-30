public class Problem1 {
    public static void main(String[]args) {
        System.out.printf("-------------------------------%n     Java's Primitive Types%n     (printf table example)%n-------------------------------%n");
        System.out.printf("|  Category  |  Name  |  Bits  |%n-------------------------------%n");
        System.out.printf("|  Floating  | double |  %04d  |%n", 64);
        System.out.printf("|  Floating  | float  |  %04d  |%n", 32);
        System.out.printf("|  Integral  | long   |  %04d  |%n", 64);
        System.out.printf("|  Integral  | int    |  %04d  |%n", 32);
        System.out.printf("|  Integral  | char   |  %04d  |%n", 16);
        System.out.printf("|  Integral  | short  |  %04d  |%n", 16);
        System.out.printf("|  Integral  | byte   |  %04d  |%n", 8);
        System.out.printf("|  Boolean   | boolean|  %04d  |%n", 1);
        System.out.printf("-------------------------------%n");
    }
}