interface parent1{
    void method1(); 
}
interface parent2{
    void method1(); 
}

class child1 implements parent1,parent2{
    public void method1(){
        System.out.println("bring water from parent1 and parent2 ");
    }
}
        
class subchild1 extends child1{ 
    public void method1(){
        System.out.println("bring water from child1 to sunchild1");
    }
}
class subchild2 extends child1{ 
    public void method1(){
        System.out.println("bring water from child1 to sunchild2");
    }
}


public class Hybrid {
    public static void main(String[] args) {
        child1 c1=new child1();
        subchild1 sc1=new subchild1();
        subchild2 sc2=new subchild2();

        c1.method1();
        sc1.method1();
        sc2.method1();
    }
    
}
