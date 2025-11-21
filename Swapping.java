//Swapping the numbers

import java.util.Scanner;

class Swapping{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Using 3 Variables :");
		System.out.println("Enter 2 Numbers");
		int a,b,c,x,y;
		a = sc.nextInt();
		b = sc.nextInt();
		c=a;
		a=b;
		b=c;
		System.out.println("A is = "+a);
		System.out.println("B is = "+b);
		System.out.println("Using 2 Variables :");
		System.out.println("Enter Two numbers : ");
		x = sc.nextInt();
		y = sc.nextInt();
		x = x + y;
		y = x - y;
		x = x - y;
		System.out.println("x is = "+x);
		System.out.println("y is = "+y);
	}
}

//a = a+b;
//b = a-b;
//a = a-b;