/*Swap two numbers (using third variable)*/

package basic;

import java.util.Scanner;

public class Que_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter First Number : ");
		int num1=sc.nextInt();
		
		System.out.print("Enter Second Number : ");
		int num2=sc.nextInt();
		
		int temp=num1;
		num1=num2;
		num2=temp;
		
		System.out.println("After Swapping Number:");
		System.out.println("First Number : "+num1);
		System.out.println("Second Number : "+num2);
	}
}
