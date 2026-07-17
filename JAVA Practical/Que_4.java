/*Find the largest of two numbers.*/

package basic;

import java.util.Scanner;

public class Que_4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter A : ");
		int a=sc.nextInt();
		
		System.out.print("Enter B : ");
		int b=sc.nextInt();
		
		if(a>b)
		{
			System.out.println("A is Grater Then B");
		}
		else
		{
			System.out.println("B is Grater Then A");
		}
	}
}
