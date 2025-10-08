public class ExceptionCase {
    public static void main(String[] args) {
        int a=10,b=0;

       try{
         int  c=a/b;
        System.out.println("Division Is: "+c);
       }
       catch( Exception e){
        System.out.println("it is not possible to divide by 0");
       }

        int d=a+b;
        System.out.println("Addition Is: "+d);
    }
    
}
