// WAP using parameterised constructor to check given number is prime or not.

class CheckPrimePara
{
	public CheckPrimePara(int num)
	{
		if (num < 2)
			System.out.println("The given Number "+num+" is not Prime");
	}
	public static void main(String [] args)
	{
		CheckPrimePara obj = new CheckPrimePara(4);
	}
} 