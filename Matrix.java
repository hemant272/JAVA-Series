import java.util.Scanner;
class Matrix
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		int [][]arr;
		int i,j,row,col,status = 0,count=0;

		System.out.print("\nEnter the Number of rows : ");
		row = sc.nextInt();
		System.out.print("\nEnter the Number of Columns : ");
		col = sc.nextInt();

		System.out.println("\nEnter the Values to the Matrix : ");
		arr = new int[row][col];
		for(i=0; i<row; i++)
		{
			for(j=0;j<col;j++)
			{
				arr[i][j] = sc.nextInt();
			}
		}
		System.out.println("\n======  Matrix  ======");
		for(i=0;i<row;i++)
		{
			for(j=0;j<col;j++)
			{
				System.out.print(" "+arr[i][j]);
				int k = arr[i][j];
				for(int p=2; p<k;p++)
				{
					if(k%p==0)
					{
						status = 1;
						break;
					}
				}
				if(status == 0)
				{
					count = count +1;
				}
			}
			System.out.println("");
		}
		System.out.println("======  Prime Check  ======");
		System.out.println("\nCount of prime numbers in this matrix is : "+count);
	}
}