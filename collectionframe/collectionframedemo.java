package collectionframe;

//collectionframe using arraylist interface
import java.util.ArrayList;
public class collectionframedemo{
	public static void main(String[] args) {
		ArrayList<Integer> s=new ArrayList<>();
		s.add(100);
		s.add(20);
		s.add(30);
		System.out.println(s);
		System.out.println(s.get(1));
		System.out.println(s.contains(20));
		s.remove(1);
		System.out.println(s);
	}
}
