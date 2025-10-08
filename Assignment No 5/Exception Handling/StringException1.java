public class StringException1 {
     public static void main(String[] args) {
        try{
            int Roll=Integer.parseInt("Ram");
        System.out.println(Roll);
        }
       catch(NumberFormatException e){
			System.out.println("Error :"+e);
		}


    }
    
}
