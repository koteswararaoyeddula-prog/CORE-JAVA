package LinkedList;

//LinkedList using HashTree
import java.util.*;
public class HashTree{
	public static void main(String[] args) {
		TreeSet<Integer> mark=new TreeSet<>();
		mark.add(45);
		mark.add(67);
		mark.add(89);
		mark.add(90);
		System.out.println("The first element "+mark.first());
		System.out.println("The last element "+mark.last());
		System.out.println(mark.higher(67));
		System.out.println(mark.lower(67));
		
	}
}


