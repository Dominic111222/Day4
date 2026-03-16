package Day4;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Exercise {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        FileWriter writer = new FileWriter("data.txt123", true);

        while(true) {

            System.out.println("Enter text:");
            String text = sc.nextLine();
            if(text.equals("exit")) {
                break;
            }
            writer.write(text + "\n");
            writer.flush(); 
        }
        writer.close();
        System.out.println("Program ended.");
    }
}