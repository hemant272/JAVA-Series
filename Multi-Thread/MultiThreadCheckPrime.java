// WAP to check Prime Number

import java.util.Scanner;
class MultiThreadCheckPrime extends Thread
{
	public void run()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to Check the Prime Number");
		int n = sc.nextInt();
		int status = 0;
		for(int i=2;i<n;i++)
		{
			if(n%i == 0)
			{
				status = 1;
				break;
			}
		}
		if(status == 0)
		{
			System.out.println("This is Prime");
		}
		else
		{
			System.out.println("This is not Prime");
		}
	}
	public static void main(String [] args)
	{
		MultiThreadCheckPrime ob1 = new MultiThreadCheckPrime();
		ob1.start();
	}
}