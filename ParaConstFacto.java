//
class ParaConstFacto
{
	public ParaConstFacto(int num)
	{
		int f=1,i;
		for(i=1;i<=num;i++)
		{
			f = f*i;
		}
		System.out.println("The Factorial of "+num+" is : "+f);
	}
	public static void main(String [] args)
	{
		ParaConstFacto obj = new ParaConstFacto(6);
	}
}