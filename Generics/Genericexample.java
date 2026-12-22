package Generics;

import java.util.ArrayList;
public class Genericexample {
public static void main(String[] args) {
	ArrayList<Integer> List=new ArrayList<>();
	List.add(190);
	List.add(567);
	List.add(25);
	Integer num=List.get(2);
	System.out.println(num);
}
}

