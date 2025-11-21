class Library
{
	void libraryOperation()
	{
		System.out.println("This is the Example of Method Overloading");
	}
	void libraryOperation(int bookCount)
	{
		System.out.println("Number of books available in the Library is: "+bookCount);
	}
	public static void main(String [] args)
	{
		Library lib = new Library();
		lib.libraryOperation();
		lib.libraryOperation(103);
	}
}