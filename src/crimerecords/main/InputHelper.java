package crimerecords.main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHelper {
	
	
	public static int readInt(Scanner sc) {
		
		while(true) {
			try {
				return sc.nextInt();
			}
			catch(InputMismatchException e) {
				System.out.println("   ⚠️ Invalid Input! Please enter a number.");
                System.out.print("   👉 Try again: ");
                sc.nextLine();
			}
		}
	}

}
