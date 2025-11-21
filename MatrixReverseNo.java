import java.util.Scanner;
class MatrixReverseNo
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		int [][]arr;
		int [][]rev;
		int i,j,row,col,m;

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
			}
			System.out.println("");
		}
		System.out.println("======  Reverse of Each  ======");
		for(i=0;i<row;i++)
		{
			for(j=0;j<col;j++)
			{
				while(arr[i][j]>0)
				{
					m = arr[i][j]/10;
					rev[i][j] = rev[i][j] * 10 +m;
					arr[i][j] = arr[i][j] /10;
				}
				System.out.print(" "+rev[i][j]);
			}
			System.out.println("");
		}
	}
}