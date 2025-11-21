//Multidimentional Array
import java.util.Scanner;
class MultiArray
{
	public static void main(String [] args)
	{
		int a[][];
		int i,j,r,c,max=0,min;
		System.out.println("Enetr Number of rows :");
		Scanner sc = new Scanner(System.in);
		r = sc.nextInt();
		System.out.println("Enetr Number of Columns :");
		c = sc.nextInt();
		a = new int[r][c];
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
		System.out.println("Value in Matrix are");
		for(i=0;i<r;i++)
		{
			for(j=0;j<c;j++)
			{
				System.out.println(a[r][c]);
			}
		}
	}
}