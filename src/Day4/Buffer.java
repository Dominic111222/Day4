package Day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Logger;

public class Buffer {
	private static final Logger Logger = 
			java.util.logging.Logger.getLogger(FileReaderExample.class.getName());
    public static void main(String[] args) {

//        BufferedReader reader = new BufferedReader(new FileReader("data.txt123"));
//
//        String line;
//
//        while((line = reader.readLine()) != null)
//        {
//            System.out.println(line);
//        }
//
//        reader.close();
    	
    	try(BufferedReader reader = 
    			new BufferedReader(new FileReader("data.txt123")))
    	{
    		 String line;
    	    	
 	        while((line = reader.readLine()) != null)
 	        {
 	            Logger.info(line);
 	        }
    	}
    	catch(IOException e)
    	{
    		Logger.severe("file reading error:"+e.getMessage());
    	}
    
    	
    
    }
}