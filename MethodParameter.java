class MethodParameter
{
	void sum(int a,int b)
	{
		System.out.println("Sum is :"+(a+b));
	}
	public static void main(String [] Args)
	{
		MethodParameter obj = new MethodParameter();
		obj.sum(40,30);
	}
}