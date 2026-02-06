package PROGRAM;

import java.util.Scanner;

public class operater {

	public static void main(String[] args) {
		
	
	int a,b;
	
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter A :");
	a=sc.nextInt();
	
	System.out.print("Enter B :");
	b=sc.nextInt();
	
	int add= a+b;
	int sub= a-b;
	int mul= a*b;
	int div= a/b;
	
	System.out.println("Addition : "+add);
	System.out.println("Subtraction : "+sub);
	System.out.println("multiplication : "+mul);
	System.out.println("Division : "+div);
	
	}
}