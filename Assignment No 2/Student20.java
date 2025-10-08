
public class Student20 {
    int roll;
    String name;
    int marks;
   
    public Student20(int r, String n, int m) {
        this.roll = r;
        this.name = n;
        this.marks = m;
    }

   public void Display(){
        System.out.println("Name: " + name + "\nRoll: " + roll + "\nMarks: " + marks);

   }
    public static void main(String[] args) { 
        Student20 s1 = new Student20(83,"Ram",100);
        s1.Display();
       

    }      

}
