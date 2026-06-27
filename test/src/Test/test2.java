package Test;

public class test2 {
    static void main() {
        for (int i = 1; i <=3; i++) {
            for (int i1 = i; i1 <= 2; i1++) {
                System.out.print(" ");
            }

            for (int i1 = 1; i1 <= i; i1++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2; j++) {
                System.out.print("*");
            }
            for (int i1 = 2; i1 <= i; i1++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
