import java.util.*;

public class Student2 {
    int roll;
    String name;

    public Student2() {
        roll = 83;
        name = "Rameshwar";
        System.out.println("\nStudent Information:");
        System.out.println("Roll Number:" + roll);
        System.out.println("Student name:" + name);

    }

    public Student2(Student2 obj) {
        System.out.println("\nStudent Information:");
        System.out.println("Roll Number:" + obj.roll);
        System.out.println("Student name:" + obj.name);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student2 s = new Student2();

       

        Student2 s1 = new Student2(s);

    }

}
