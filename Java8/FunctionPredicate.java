package Java8;

import java.util.function.Predicate;

public class FunctionPredicate {
	public static void main(String[] args) {
		Predicate<Integer> checkEven=n->n%2==0;
		System.out.println(checkEven.test(12));
		System.out.println(checkEven.test(89));
	}

}
