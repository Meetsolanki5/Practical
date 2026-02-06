package PROGRAM;

import java.util.Scanner;
public class ReverseNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int num;
		int digit;
		System.out.println("Enter A Number : ");
		num=sc.nextInt();
		
		int reverse = 0;
		
		while(num>0)
		{
			digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num/10;
		}
		
		System.out.println("Reversed Number is "+reverse);
		
	}
}
