/*Check whether a year is a leap year.*/

package basic;

import java.util.Scanner;

public class Que_8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter year : ");
		int year=sc.nextInt();
		
		if(year%4==0)
		{
			System.out.println(year +" is a Leap Year");
		}
		else
		{
			System.out.println(year +" is not a Leap Year");
		}
	}
}
