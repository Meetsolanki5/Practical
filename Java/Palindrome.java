package PROGRAM;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num,digit;
		
		System.out.print("Enter A Number : ");
		num=sc.nextInt();
		
		int Original= num;
		int Reverse = 0;
		
		while(num>0)
		{
			digit=num%10;
			Reverse = Reverse * 10+digit;
			num = num/10;
		}
		
		if(Original== Reverse)
		{
			System.out.println(Original +" is Palindrome");
		}
		else 
		{
			System.out.println(Original +" is not Palindrome");
		}
	}
}
