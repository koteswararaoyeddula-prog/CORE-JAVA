package ExceptionHandling;

import java.io.*;
public class CheckException {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by Kotesh");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
		}
}
