/*Check whether a number is even or odd.*/

package basic;

import java.util.Scanner;

public class Que_6 {

		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number : ");
		int num=sc.nextInt();
		
		if(num%2==0)
		{
			System.out.println("Number is Even");
		}
		else
		{
			System.out.println("Number is Odd");
		}
	}
}
