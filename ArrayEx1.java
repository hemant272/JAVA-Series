//
import java.util.Scanner;

class ArrayEx1
{
	public static void main(String [] args)	
	{
		int [] years;
		int n,i;
		System.out.println("How many value you want to store in array");
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		years = new int[n];
		for(i=0;i<n;i++)
		{
			System.out.println("Enter Year at Index["+i+"]");
			years[i] = sc.nextInt();
		}
		System.out.println("Information in Array");
		for(i=0;i<n;i++)
		{
			System.out.println("["+i+"]="+years[i]);
		}
	}
}