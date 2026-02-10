package PROGRAM;

import java.util.Scanner;

public class Multi_table {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num,i;
		
		System.out.print("Enter a Number : ");
		num=sc.nextInt();
		
		System.out.println("Multipication Table Is " + num);
		
		for(i=1;i<=10;i++)
		{
			System.out.println(num+"*"+i+"="+(num*i));
		}
	}
}
