import java.util.Scanner;

public class j1_5 {

    public static long fact(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите число для вычисления факториала: ");
        int number = sc.nextInt();

        System.out.println(number + "! = " + fact(number));


    }
}