package ArrayCodes;
public class Class_2
{
	public int countPalindrome()
	{
		int array1[];
		array1 = new int[5];
		array1[0] = 121;
		array1[1] = 123;
		array1[2] = 456;
		array1[3] = 33;
		array1[4] = 456;
		
		int rev=0,m,i,temp,count=0;
		for(i=0;i<5;i++)
		{
			rev = 0;
			temp = array1[i];
			while(array1[i]>0)
			{
				m = array1[i]%10;
				rev = rev*10+m;
				array1[i]=array1[i]/10;
			}
			if(rev == temp)
				count += 1;
		}
		return count;
	}
	
	public int countPrime()
	{
		int array1[];
		array1 = new int[5];
		array1[0] = 5;
		array1[1] = 123;
		array1[2] = 7;
		array1[3] = 33;
		array1[4] = 11;
		
		int i,k,count=0,status=0;
		for(i=0;i<5;i++)
		{
			status = 0;
			for(k=2;k<array1[i];k++)
			{
				if(array1[i]%k==0)
				{
					status = 1;
				}
			}
			if(status == 0)
			{
				count++;
			}
		}
		return count;
	}
	
	public int countArmstrong()
	{
		int array1[];
		array1 = new int[5];
		array1[0] = 153;
		array1[1] = 123;
		array1[2] = 7;
		array1[3] = 3;
		array1[4] = 1;
		
		int i,k,count=0,status=0;
		for(i=0;i<5;i++)
		{
			int m,sum=0,temp=array1[i];
			while(array1[i]!=0)
			{
				m=array1[i]%10;
				sum = sum +(m*m*m);
				array1[i] = array1[i]/10;
			}
			if(sum == temp)
				count++;
		}
		return count;
	}
	
	public int MatrixSum()
	{
		int array1[][];
		array1 = new int[2][3];
		array1[0][0] = 1;
		array1[0][1] = 2;
		array1[0][2] = 3;
		array1[1][0] = 4;
		array1[1][1] = 5;
		array1[1][2] = 6;
		
		int array2[][];
		array2 = new int[2][3];
		array2[0][0] = 7;
		array2[0][1] = 8;
		array2[0][2] = 9;
		array2[1][0] = 10;
		array2[1][1] = 11;
		array2[1][2] = 12;
		
		int sum = 0,i,j;
		for(i=0;i<2;i++)
		{
			for(j=0;j<3;j++)
			{
				sum = array1[i][j] + array2[i][j];
			}
		}
		return sum;
	}
	
	public void MatrixTranspose()
	{
		int array1[][];
		array1 = new int[3][3];
		array1[0][0] = 1;
		array1[0][1] = 2;
		array1[0][2] = 3;
		array1[1][0] = 4;
		array1[1][1] = 5;
		array1[1][2] = 6;
		array1[2][0] = 7;
		array1[2][1] = 8;
		array1[2][2] = 9;
		
		int i,j,sum=0;
		System.out.println("Before Transpose : ");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print(array1[i][j]+" ");
			}
			System.out.println("");
		}
		
		System.out.println("After Transpose : ");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				System.out.print(array1[j][i]+" ");
			}
			System.out.println("");
		}
	}
}