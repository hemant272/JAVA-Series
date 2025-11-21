class VarArgs
{
	void sum(int ...a)
	{
		int addition = 0,i;
		for(i=0;i<a.length;i++)
		{
			addition = addition + a[i];
		}
		System.out.println("Addition is : "+addition);
	}
	public static void main(String [] args)
	{
		VarArgs obj = new VarArgs();
		obj.sum(1,2,3,4,5,6,7,8,9,10);
	}
}