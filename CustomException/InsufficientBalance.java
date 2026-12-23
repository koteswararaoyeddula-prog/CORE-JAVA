package CustomException;
//checked Exception
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}
public class InsufficientBalance {
      static void withdraw(int balance,int amount) throws InsufficientBalanceException{
    	  if(amount>balance) {
    		  throw new InsufficientBalanceException("Insufficient balance");
    	  }
    	  System.out.println("Withdraw complete");
      }
      public static void main(String[] args) {
    	  int balance=10000;
    	  try {
    		  withdraw(balance,5000);
    	  }
    	  catch(InsufficientBalanceException e) {
    		  System.out.println(e.getMessage());
    	  }
      }
}
