/*Find the ASCII value of a character.*/

package basic;

import java.util.Scanner;

public class Que_9 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a Character : ");
		char ch=sc.next().charAt(0);
		
		int ascii = (int) ch;
		
		System.out.println("ASCII Value of "+ch+" is : "+ascii);
	}
}
