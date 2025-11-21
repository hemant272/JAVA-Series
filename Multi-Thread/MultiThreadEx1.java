class MultiThreadEx1 extends Thread
{
	public void run()
	{
		System.out.println("This is Thread Execution");
	}
	public static void main(String [] args)
	{
		System.out.println("This is main Thread");
		MultiThreadEx1 ob1 = new MultiThreadEx1();
		ob1.start();
		MultiThreadEx1 ob2 = new MultiThreadEx1();
		ob2.start();
		MultiThreadEx1 ob3 = new MultiThreadEx1();
		ob3.start();
	}
}