class Array1{
  public static void main(String args[]){
	
	 try{
	  int a[] = {1,2,3,4,5,6,7};
	  a[9]=10;
	}
	catch(ArrayIndexOutOfBoundsException e){
		System.out.println("Array Index is Out of bound");
	}
   }
	
   }
