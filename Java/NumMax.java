package PROGRAM;

import java.util.Scanner;

public class NumMax {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a,b,c;
		
		System.out.print("Enter A : ");
		a=sc.nextInt();
		
		System.out.print("Enter B : ");
		b=sc.nextInt();
		
		System.out.print("Enter C : ");
		c=sc.nextInt();
		
		System.out.println();
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("A is MAX");
			}
			else
			{
				System.out.println("C is MAX");
			}
		}
		else
		{
			if(b>c)
			{
				System.out.println("B is MAX");
			}
			else
			{
				System.out.println("C is MAX");
			}
		}
	}
}
