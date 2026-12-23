package ExceptionHandling;

public class ThrowKeyword {
 public static void main(String[] args) {
	 int age=40;
	 if(age<18) {
		 throw new ArithmeticException(
			 "Not Eligible to Vote"
		 );
		 }
		 System.out.println("Eligible to Vote");	 
 }
}

