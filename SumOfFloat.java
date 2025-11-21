/* WAP to calculate the addition of */

import java.util.Scanner;
class SumOfFloat{
	public static void main(String[] args){
		float a,b,sum;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two float numbers : ");
		a = sc.nextFloat();
		b = sc.nextFloat();
	
		sum = a+b;
		System.out.println("Sum is : "+sum);
		
	}
}