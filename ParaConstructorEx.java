// Parameterised Constructor
class ParaConstructorEx
{
	int x = 10,y = 100;
	public ParaConstructorEx(int p,int q)
	{
		x = p;
		y = q;
	}
	void print()
	{
		System.out.println("X is :"+x);
		System.out.println("Y is :"+y);
	}
	public static void main(String [] args)
	{
		ParaConstructorEx obj = new ParaConstructorEx(3,6);
		obj.print();
	}
}