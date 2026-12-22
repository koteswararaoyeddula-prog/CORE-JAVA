package ExceptionHandling;

public class ExceptionHandlingExample {
     public static void main(String[] args) {
    	 try {
    		 int a=10;
    		 int b=0;
    		 int r=a/b;
    		 System.out.println(r);
    	 }
    	 catch(Exception e) {
    		 System.out.println("can't divide by Zero");
    		 System.out.println(e.getMessage());
    	 }
     }
}
