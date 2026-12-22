package Java8;

import java.util.function.Supplier;
import java.util.Random;
public class SupplierFunctionalInterface {
public static void main(String[] args) {
	Supplier<Integer> random=() ->new Random().nextInt(100000);
	System.out.println(random.get());
}
}

