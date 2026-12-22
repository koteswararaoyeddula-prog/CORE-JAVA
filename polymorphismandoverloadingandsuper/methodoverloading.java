package polymorphismandoverloadingandsuper;

public class methodoverloading {
	 static void dog() {
		 System.out.println("hello");
	 }
	 static void dog(int a,int b) {
		 System.out.println("Hii");
	 }
	 static void dog(int d,float c) {
		 System.out.println("Bye");
	 }
	 public static void main(String[] args) {
		 dog();
		 dog(10,20);
		 dog(10,20f);
	 }
	}
