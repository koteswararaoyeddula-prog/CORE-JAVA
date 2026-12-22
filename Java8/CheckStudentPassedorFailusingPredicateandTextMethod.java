package Java8;

import java.util.function.Predicate;

public class CheckStudentPassedorFailusingPredicateandTextMethod {
	public static void main(String[] args) {
		Predicate<Integer> result=marks-> marks >=40;
		System.out.println("student 1"+result.test(50));
		System.out.println("student 2"+result.test(43));
	}

}
