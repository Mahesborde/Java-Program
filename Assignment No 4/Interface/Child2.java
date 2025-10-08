interface Father{
    public void bringWater();
}
interface Mother{
    public void bringWater();
}

interface Child1 extends Father,Mother{

public void bringWater();
    
}
public class Child2 implements Child1{

    public void bringWater(){
        System.out.println("Bring Water");
    }

    public static void main(String[] args) {
      
        Child2 c=new Child2();

        c.bringWater();
    }
    
}
