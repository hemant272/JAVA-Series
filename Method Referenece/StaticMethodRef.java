import java.util.*;
class Utility { 
	public static void printMsg(String msg)
	{ 
		System.out.println("Message: " + msg); 
	} 
	public static void Display(String msg)
	{
		System.out.println("Message to Display: "+msg);
	}
} 
class StaticMethodRef 
{ 
	public static void main(String[] args) 
	{ 
		List<String> messages = Arrays.asList("Hi", "Welcome", "Bye"); 
		messages.forEach(Utility::printMsg);  // Reference to static method 

		List<String> messages1 = Arrays.asList("Hi", "Welcome", "Bye"); 
		messages.forEach(Utility::Display);  // Reference to static method 
	} 
}