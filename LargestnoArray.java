// WAP to fnd ot lagest nmber of array


import java.util.Scanner;

class LargestnoArray
{
	public static void main(String [] args)	
	{
		int a[][];
		int i,j,r,c,max=0,min;
		System.out.println("How many rows ");
		Scanner sc = new Scanner(System.in);
		r = sc.nextInt();
		System.out.println("How many rows ");
		c = sc.nextInt();
		a = new int [r][c];
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				System.out.println("["+i+"]["+j+"]");
				a[i][j] = sc.nextInt();
				if(a[i][j]>max)
				{
					max = a[i][j];
				}
			}
		}
		System.out.println("largest element is : "+max);
		min = max;
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				if(a[i][j]<min)
				{
					min = a[i][j];
				}
			}
		}
		System.out.println("smallest element is : "+min);
	}
}