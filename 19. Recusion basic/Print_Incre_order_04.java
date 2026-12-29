import java.util.*;

public class Print_Incre_order_04 {
    public static void Print_inc(int n) {
        if (n == 0) {
            return;

        }

        Print_inc(n - 1);
        System.out.print(n + " ");

    }

    public static void main(String[] args) {
        int n = 5;
        Print_inc(n);

    }

}
