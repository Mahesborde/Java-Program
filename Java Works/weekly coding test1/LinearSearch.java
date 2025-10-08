import java.util.*;

public class LinearSearch {
    Scanner sc = new Scanner(System.in);

    public void Linearsearch() {

        System.out.print("Enter Size of array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter Array Element");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Element " + i + " :");
            int num = sc.nextInt();
            arr[i] = num;
        }

        System.out.print("Enter element to search:");
        int search = sc.nextInt();

        for (int i = 0; i < size; i++) {
            if (search == arr[i]) {
                System.out.println("Element " + arr[i] + " found at index " + i);
            }
        }

    }

    public void Binarysearch() {
        boolean found = false;
        System.out.print("Enter Size of array:");
        int size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter Array Element");
        for (int i = 0; i < size; i++) {
            System.out.print("Enter Element " + i + " :");
            int num = sc.nextInt();
            arr[i] = num;
        }

        System.out.print("Enter element to search:");
        int search = sc.nextInt();

        int l = 0, h = size - 1;
        while (l <= h) {
            int m = (l + h) / 2;

            if (arr[m] == search) {
                System.out.println("Element found at index " + m);
                found = true;
                break;
            } else if (arr[m] < search) {
                l = m + 1;
            } else {
                h = m - 1;

            }
        }
        if(!found){
         System.out.println("Element Not found");
        }      

    }

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

        LinearSearch l = new LinearSearch();
        System.out.println("1.Linear Search\n2.Binary Search");
        System.out.print("Enter your choice: ");
        int ch=sc.nextInt();

        if (ch==1) {
            l.Linearsearch();
        }
        else if (ch==2) {
            l.Binarysearch();
        }
        else{
            System.out.println("Enter valid choice");
        }

    }

}
