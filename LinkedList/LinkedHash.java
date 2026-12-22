package LinkedList;

//LinkedHashMap
import java.util.LinkedHashMap;

public class LinkedHash{
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> students=new LinkedHashMap<>();
		students.put(101, "Rahul");
		students.put(102,"priya");
		students.put(103, "kiran");
		students.put(104, "sneha");
		Object[] keys=students.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=students.get(key);
			System.out.println("Id " + key  + " Name " + value);
		}
	}
}