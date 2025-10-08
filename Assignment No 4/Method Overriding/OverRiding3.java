class Data3 {
    int sal;

    Data3() {
        sal = 10000;
        System.out.println("Parent Salary: " + sal);
    }
}

class OverRiding3 extends Data3 {
    int sal;

    OverRiding3() {
        super();
        sal = 15000;
        System.out.println("Child Salary: " + sal);
        System.out.println("Parent Salary using super: " + super.sal);
    }

    public static void main(String[] args) {
        OverRiding3 obj = new OverRiding3();
    }
}
