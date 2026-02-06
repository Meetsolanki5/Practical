package PROGRAM;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int num;
		
		System.out.print("Enter a Number : ");
		num=sc.nextInt();
		
		int Original = num;
		int sum = 0;
		
		while(num>0)
		{
			int digit = num%10;
			sum = sum+(digit*digit*digit);
			num = num/10;
		}
		
		if(Original == sum)
		{
			System.out.println(Original+" is Armstrong Number");
		}
		else
		{
			System.out.println(Original+" is not Armstrong Number");
		}
	}
	
}
