package PROGRAM;

import java.util.Scanner;

public class PrimeIF {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int i,num;
		boolean isPrime = true;
		
		System.out.print("Enter Number : ");
		num=sc.nextInt();
		
		if(num<=1)
		{
			isPrime=false;
		}
		else
		{
			for(i=2;i<=num/2;i++)
			{
				if(num%i==0)
				{
					isPrime=false;
				}
			}
		}
		
		if(isPrime)
		{
			System.out.println(num +" is Prime Number");
		}
		else
		{
			System.out.println(num+" is not Prime Number");
		}
	}
	
}
