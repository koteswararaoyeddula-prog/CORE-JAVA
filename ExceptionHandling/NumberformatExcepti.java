package ExceptionHandling;

public class NumberformatExcepti {
  public static void main(String[] args) {
	  String value="ABc";
	  try {
		  int number=Integer.parseInt(value);
		  System.out.println(number);
	  }
	  catch(NumberFormatException e) {
		  System.out.println("Invalid number format");
		  System.out.println(e.getMessage());
	  }
  }
}
