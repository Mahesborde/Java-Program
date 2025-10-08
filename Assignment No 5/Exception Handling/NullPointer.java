public class NullPointer {
    public static void main(String[] args) {
        try{
            String s="Ram";
            System.out.println(s.length());
        }
        catch(NullPointerException e){
            System.out.println("NullPointerException"+e);

        }
    }
}
