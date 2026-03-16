package Day4;

import java.io.*;

public class UnChecked {
	public static void main(String[] args) {
//		String str = null;
//		System.out.println(str.length());
		

		        try {
		            validateAge(17);
		        } 
		        catch (IllegalArgumentException e) {
		            e.printStackTrace();
		        }

		        System.out.println("finished");
		    }

		    private static void validateAge(int age) {

		        if (age < 18) {
		            throw new IllegalArgumentException("Age must be 18+");
		        }

		    }
		}
