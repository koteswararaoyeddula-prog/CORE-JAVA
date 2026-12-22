package LinkedList;

import java.util.LinkedList;
public class Linked {
public static void main(String[]args) {
	LinkedList<String> ground=new LinkedList<>();
	ground.add("Gani");
	ground.add("Mahesh");
	ground.add("Hemanth");
	ground.addFirst("ADD");
	ground.addLast("Last");
	System.out.println(ground);
	ground.removeFirst();
	ground.removeLast();
	System.out.println(ground);
}
}