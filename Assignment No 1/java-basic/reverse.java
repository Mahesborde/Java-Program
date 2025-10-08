import java.util.*;

public class reverse {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n = sc.nextInt();
                System.out.println("\nAscending order:");

        for (int i = 1; i <=n; i++) {
            System.out.println(i);
        }
        System.out.println("Reverse Order:");
        for (int i = n; i >= 1; i--) {
            System.out.println(i);
        }
        sc.close();
    }

}
