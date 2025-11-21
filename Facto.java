/*Wap using for and while and do-while loop to print factorial of given number */
import java.util.Scanner;

class Facto
{
	public static void main(String [] args)
	{
		System.out.println("Enter number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int i=1,f=1;
		for(;i<=n;)
		{
			System.out.println(i);
			i++;
		}
	}
}