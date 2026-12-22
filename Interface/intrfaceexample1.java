package Interface;

//interfaceexample1 
interface Calculator1{
	double add1();
	double sub1();
	
}
class Are implements Calculator1{
	public double add1(double a,double b){
		System.out.println(a+b);
		return a+b;
		
	}
	public double sub1(double a,double b) {
		System.out.println(a-b);
		return a-b;
	}
	public double add1() {
		return 0;
	}
	public double sub1() {
		return 0;
	}
	//public double add2() {
		//double a=10;
	//	double b=10;
		//return a+b;
	//}
	//public double sub2() {
		//double a=10;
		//double b=10;
		//return a-b;
//	}
	public class intrfaceexample1{
		public static void main(String []args) {
			Are a=new Are();
			a.add1(10,20);
			a.sub1(10,10);
		}
	}
}
