import java.util.Scanner;
class Class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите колличество числе в массиве");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Введите числа массива");
        for (int I=0; I<n; I++){
            arr [I] = sc.nextInt();
        }
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        double avg = (double) sum / arr.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
    }
}