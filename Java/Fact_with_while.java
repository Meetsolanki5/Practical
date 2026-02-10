package PROGRAM;

import java.util.Scanner;

public class Fact_with_while {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		System.out.print("Enter a Number : ");
		num=sc.nextInt();
		
		int fact = 1;
		int i = 1;
		
		while(i<=num)
		{
			fact=fact*i;
			i++;
		}
		
		System.out.println("Factorial of "+num+" = "+fact);
	}
}
