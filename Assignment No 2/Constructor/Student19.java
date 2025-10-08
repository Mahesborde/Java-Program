
public class Student19 {
    int roll;
    String name;
    int marks;
    int age;
    int sum, avg;

    public Student19() {
        roll = 83;
        name = "Ram";
        System.out.println("Name: " + name + "Roll: " + roll);
    }

    public Student19(int r, String n) {
        roll = r;
        name = n;
        System.out.println("Name: " + name + "Roll: " + roll);
    }

    public Student19(int r, String n, int m) {
        roll = r;
        name = n;
        marks = m;
        System.out.println("Name: " + name + "Roll: " + roll + "Marks: " + m);
    }

    public Student19(int r, String n, int m, int a) {
        roll = r;
        name = n;
        marks = m;
        age = a;
        System.out.println("Name: " + name + "Roll: " + roll + "Marks: " + m + "Age: " + age);
    }

    public Student19(int m1, int m2, int m3, int m4, int m5) {
        sum = m1 + m2 + m3 + m4 + m5;
        avg = sum / 5;
        System.out.println("Sum: " + sum + " Average: " + avg);
    }

    public static void main(String[] args) {
        Student19 s1 = new Student19();
        Student19 s2 = new Student19(83, "Ram");
        Student19 s3 = new Student19(90, "KBS", 100);
        Student19 s4 = new Student19(90, "Yuvi", 100, 19);
        Student19 s5 = new Student19(10, 20, 30, 40, 50);

    }      

}
