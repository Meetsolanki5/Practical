package basic;

import java.util.Scanner;

public class Que_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter First Number : ");
		int a=sc.nextInt();
		
		System.out.println("Enter Second Number : ");
		int b=sc.nextInt();
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After Swapping Numbers:");
		System.out.println("First Number : "+a);
		System.out.println("Second Number : "+b);
		
	}
}
