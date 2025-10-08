import java.util.*;

public class Student {
    int roll;
    String name;

    public Student() {
        roll = 83;
        name = "Rameshwar";
        System.out.println("\nStudent Information:");
        System.out.println("Roll Number:" + roll);
        System.out.println("Student name:" + name);

    }

    public Student(int roll, String name) {
        System.out.println("\nStudent Information:");
        System.out.println("Roll Number:" + roll);
        System.out.println("Student name:" + name);

    }

    public static void main(String[] args) {

        int roll;
        String name;
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.println("\nEnter roll:");
        roll = sc.nextInt();

        System.out.println("Enter Name:");
        name = sc.next();

        Student s1 = new Student(roll, name);

    }

}
