import java.util.*;

public class alternatesum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, sum = 0;
        boolean operator = true;
        do {
            System.out.print("Enter A Number:");
            num = sc.nextInt();
            if (operator) {
                sum += num;

            } else {
                sum -= num;

            }
            operator = !operator;

        } while (num != 0);
        System.out.println("Result is: " + sum);
        sc.close();
    }
}
