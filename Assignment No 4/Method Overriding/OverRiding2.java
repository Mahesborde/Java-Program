class Data1 {
    int sal = 10000;
    String name = "Ram";

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + sal);
    }
}

class OverRiding2 extends Data1 {
    int sal = 150000;
    String name = "Kshitij";

    void display() {
        super.display();


        System.out.println("Name: " + name);
        System.out.println("Salary: " + sal);
    }

    public static void main(String[] args) {
        OverRiding2 obj = new OverRiding2();
        obj.display();
    }
}