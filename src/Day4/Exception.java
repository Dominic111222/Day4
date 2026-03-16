package Day4;
import java.io.*;
public class Exception {
	public static void main(String[]args) {
//		try
//		{
//			int result = 10/0;
//			System.out.println(result);
//		}
//		catch(ArithmeticException e)
//		{
//			System.out.println("Cant divide by zero");
//		}finally {
//			System.out.println("Program finished");
//		}
//	}
//		try
//		{
//			FileReader file = new FileReader("data.txt");
//		}
//		catch(FileNotFoundException e)
//		{
//			System.out.println("File not found");
//		}
		
		try
		{
			readFile();
		}catch(FileNotFoundException e )
		{
			e.printStackTrace();
		}
		}
	
	private static void readFile() throws FileNotFoundException
	{
		FileReader file = new FileReader("data.txt");
	}
}
