// WAP using Variable arguments to find out the largest element

class VarArgsLargest
{
	void largest(int ...a)
	{
		int i,max = 0;
		for(i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max = a[i];
			}
		}
		System.out.println("Largest is : "max);
	}
	public static void main(String[]args)
	{
		VarArgsLargest obj = new VarArgsLargest();
		obj.largest(1,3,2,4,6,5,7,9,8);
	}
}