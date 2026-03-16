package Day4;
import java.io.*;

public class FileReaderExample {

	public static void main(String[] args) throws IOException {

		FileReader reader = new FileReader("data.txt11");

		int character;

		while((character = reader.read()) != -1)
		{
			System.out.println((char)character);
		}

		reader.close();
	}
}