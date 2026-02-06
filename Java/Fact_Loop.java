package PROGRAM;

import java.util.Scanner;

public class Fact_Loop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		System.out.println("Enter a Number : ");
		num=sc.nextInt();
		
		long factorial = 1;
		
		for(int i=1;i<=num;i++)  
		{
			factorial = factorial * i;
		}
		
		System.out.println("Factorial "+num +" = "+ factorial);
	}
}
