/* WAP take user input and calc sum and AVg*/

import java.util.Scanner;
class User_sum_avg{
	public static void main(String[] args){
		int a,b,c,d,e;
		int sum;
		float avg;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter five numbers : ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		d = sc.nextInt();
		e = sc.nextInt();
		sum = a+b+c+d+e;
		System.out.println("Sum is : "+sum);
		avg = sum/5;
		System.out.println("Average is : "+avg);
	}
}