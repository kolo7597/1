import java.util.Scanner;
public class j1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите размер массива: ");

        int size = sc.nextInt();
        int[] arr = new int[size];
        int i = 0;
        System.out.println("Введите элементы массива:");
        do {
            arr[i] = sc.nextInt();
            i++;
        } while (i < size);

        int sum = 0;
        int j = 0;
        while (j < size) {
            sum += arr[j];
            j++;
        }

        int min = arr[0];
        int max = arr[0];
        for (int k = 1; k < size; k++) {
            if (arr[k] < min)
                min = arr[k];
            if (arr[k] > max)
                max = arr[k];
        }
        System.out.println("Сумма: " + sum);
        System.out.println("Минимальный: " + min);
        System.out.println("Максимальный: " + max);

    }
}