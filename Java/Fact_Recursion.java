package PROGRAM;

import java.util.Scanner;

public class Fact_Recursion {

static int Factorial(int n)
{
	if(n==0 || n==1)
	{
		return 1;
	}
	return n * Factorial(n-1);
	
}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		System.out.println("Enter A Number : ");
		num=sc.nextInt();
		
		System.out.println("Factorial "+num+"= "+Factorial(num));
	}
}
