import java.util.LinkedHashSet;
class LinkedHashSet1
{
	public static void main(String [] args)
	{
		LinkedHashSet<String> fruits = new LinkedHashSet<>(); 
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Banana");

		//Display elements
		System.out.println("Fruits LinkedHashSet : ");
		for (String fruit : fruits)
		{
			System.out.println(fruit);
		}

		//Remove element
		fruits.remove("Mango");
		System.out.println("\nAfter Removing 'Mango' :" +fruits);

		 // Check if element exists 
        System.out.println("Contains 'Apple'? " + fruits.contains("Apple")); 
 
        // Size 
        System.out.println("Size: " + fruits.size()); 
 
        // Add null 
        fruits.add(null); 
        fruits.add(null); // Still only one null 
        System.out.println("After adding nulls: " + fruits); 
 
 
        // Clear all 
        fruits.clear(); 
        System.out.println("After clearing: " + fruits); 
	}
}