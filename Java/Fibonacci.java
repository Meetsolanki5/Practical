package PROGRAM;

import java.util.Scanner;

public class Fibonacci {

	static int fibonacci(int n)
	{
		if(n==0)
		{
			return 0;
		}
		if(n==1)
		{
			return 1;
		}
		
		return fibonacci(n-1) + fibonacci(n-2);
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		System.out.print("Enter a Number : ");
		num=sc.nextInt();
		
		System.out.println("Fibonacci Numbers Are : ");
		for(int i=0;i<=num;i++)
		{
			System.out.print(fibonacci(i)+",");
		}
	}
}
