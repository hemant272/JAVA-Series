//
class ReturnTypeEx
{
	int num;
	int addition(int a,int b)
	{
		return a+b;
	}
	public static void main(String [] args)
	{
		ReturnTypeEx obj = new ReturnTypeEx();
		int add = obj.addition(2,4);
		System.out.println("Addition is : "+add);
	}
}