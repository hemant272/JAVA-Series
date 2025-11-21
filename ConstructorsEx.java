// Constructors

class ConstructorsEx
{
	int x = 10;
	public ConstructorsEx()
	{
		x = 1000;
	}
	public void print()
	{
		System.out.println(x);
	}
	public static void main(String [] args)
	{
		ConstructorsEx obj = new ConstructorsEx();
		obj.print();
	}
}