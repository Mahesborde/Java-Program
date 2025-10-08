import java.util.*;

public class ArraySum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[10];
        System.out.println("Enter Array Element");
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter Element " + i + " :");
            int num = sc.nextInt();
            arr[i] = num;
        }

        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += arr[i];
        }

        int avg = sum / 10;

        System.out.println("Sum Is: " + sum);
        System.out.println("Average Is: " + avg);

    }

}
