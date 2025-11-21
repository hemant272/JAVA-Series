class DaemonThreadEx1 extends Thread
{
	public void run()
	{
		System.out.println("This is Daemon Thread");
	}
	public static void main(String [] args)
	{
		System.out.println("That is Daemon Thread Working background...");
		DaemonThreadEx1 ob1 = new DaemonThreadEx1();
		ob1.setDaemon(true);
		ob1.start();
	}
}