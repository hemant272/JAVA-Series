/* WAP to check a greater no in between 2 given numbers*/

import java.util.Scanner;
class If_Else
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int a,b;
		a = sc.nextInt();
		b = sc.nextInt();
		
		if (a > b)
			System.out.println("A is Greater than B");
		else
			System.out.println("B is Greater than A");
	}
}