package Java8;


interface calculator{
	int multiply(int a,int b);
}
public class LamdaWithoutCurlyBases {
public static void main(String[] args) {
	calculator c=(a,b)-> a*b;
	System.out.println(c.multiply(9,9));
}
}

