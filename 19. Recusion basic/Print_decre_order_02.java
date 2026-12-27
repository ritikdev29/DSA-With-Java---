import java.util.Scanner;

class Print_decre_order_02 {

    public static void printdec(int n) {
        if (n == 1) { // Base case
            System.out.println(n);
            return;

        }
        System.out.print(n + " ");
        printdec(n - 1);
    }

    public static void printinc(int n) {
        if (n == 1) {
            System.out.print(n + " ");
            return;

        }
        printinc(n - 1);
        System.out.print(n + " ");

    }

    public static void main(String[] args) {
        int n = 5;

        printdec(n);
        printinc(n);
    }
}