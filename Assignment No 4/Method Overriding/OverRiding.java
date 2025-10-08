class Data {
    int sal = 10000;

}

class OverRiding extends Data {
    int sal = 15000;

    void display() {
        System.out.println("Salary: " + sal);
        System.out.println("Salary: " + super.sal);
    }

    public static void main(String[] args) {
        OverRiding obj = new OverRiding();
        obj.display();
    }
}