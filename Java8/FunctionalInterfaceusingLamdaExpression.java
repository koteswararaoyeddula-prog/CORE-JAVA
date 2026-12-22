package Java8;


interface Message3{
	void show(String name);
}
public class  FunctionalInterfaceusingLamdaExpression {
	public static void main(String[] args) {
		Message3 m=(name) ->System.out.println("I AM "+name);
			
		m.show("Koteswararao");
	}

}

