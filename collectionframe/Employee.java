package collectionframe;

public class Employee {
	String name;
	int age;
	String college;
	Employee(String name,int age,String college){
		this.name=name;
		this.age=age;
		this.college=college;
	}
	void display(){
		System.out.println(name);
		System.out.println(age);
		System.out.println(college);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Kotesh",23,"Svpp");
		e.display();
		Employee e1=new Employee("Malli",34,"SVPcet");
		e1.display();
		Employee e2=new Employee("Tharak",23,"Svpp");
		e2.display();
		}
	}



