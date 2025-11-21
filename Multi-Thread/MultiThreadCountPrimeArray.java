// WAP to create a thread which will count prime number in array

import java.util.Scanner;
class MultiThreadCountPrimeArray extends Thread
{
	public void run()
	{
		int arr[] = {9,5,12,10,4};
		int i,count =0;
		for(i=2; i<arr[i]; i++)
		{
			if(arr[i] % i == 0);
			{
				count++;
			}
		}
		System.out.println(count);
		
	}
	public static void main(String [] args)
	{
		MultiThreadCountPrimeArray ob1 = new MultiThreadCountPrimeArray();
		ob1.start();
	}
}