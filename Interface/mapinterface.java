package Interface;

//mapinterface 

import java.util.*;
public class mapinterface{
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101, "chandan");
		s.put(102, "rahul");
		s.put(103, "priya");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("priya"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
	}
}
