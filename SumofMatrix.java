import java.util.Scanner;

class SumofMatrix
{
	public static void main(String [] args)	
	{
		int a[][];
		int b[][];
		int c[][];
		int i,j,r,cl;
		System.out.println("How many rows ");
		Scanner sc = new Scanner(System.in);
		r = sc.nextInt();
		System.out.println("How many cols ");
		cl = sc.nextInt();
		System.out.println("Enter number of matrix A :");
		a = new int [r][cl];
		for(i=0;i<r;i++)
		{
			for(j=0;j<cl;j++)
			{
				System.out.println("["+i+"]["+j+"]");
				a[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Enter number of Matrix B : ");
		b = new int[r][cl];
		for(i=0;i<r;i++)
		{
			for(j=0;j<cl;j++)
			{
				System.out.println("["+i+"]["+j+"]");
				b[i][j] = sc.nextInt();
			}
		}
		c = new int[r][cl];
		for(i=0;i<r;i++)
		{
			for(j=0;j<cl;j++)
			{
				c[i][j] = a[i][j]+b[i][j];
			}
		}
		System.out.println("");
		for(i=0;i<r;i++)
		{
			for(j=0;j<cl;j++)
			{
				System.out.println(c[i][j]);
			}
			System.out.println("");
		}
		
	}
}