//WAP to count even and odd nnumbers in array

import java.util.Scanner;

class ArrayEx2
{
	public static void main(String [] args)	
	{
		int [] num;
		int n,i,odd=0,even=0;
		System.out.println("How many value you want to store in array");
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		num = new int[n];
		for(i=0;i<n;i++)
		{
			System.out.println("Enter num at Index["+i+"]");
			num[i] = sc.nextInt();
			if(num[i] % 2 == 0)
			{
				even++;
			}
			else
				odd++;
		}
		System.out.println("Information in Array");
		for(i=0;i<n;i++)
		{
			System.out.println("["+i+"]="+num[i]);
		}
		System.out.println("Total count of Even number is :"+even);
		System.out.println("Total count of Odd number is :"+odd);
	}
}