
public class ParaConstructor {
    int roll;
    String name;
    public ParaConstructor(int roll,String name){
        this.roll=roll;
        this.name=name;
    }

    public void display(){
        System.out.println("Roll: "+roll+"\nName: "+name);
    }

    public static void main(String[] args) {
        ParaConstructor para=new ParaConstructor(83,"Ram" );
        para.display();
    }
}
