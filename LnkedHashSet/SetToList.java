import java.util.*;
class SetToList
{
	public static void main(String [] args)
	{
		System.out.println("Set to List Conversion : ");
		LinkedHashSet<String> set = new LinkedHashSet<>(List.of("One", "Two", "Three")); 
		LinkedHashSetList<String> list = new ArrayList<>(set); 
		System.out.println("Converted List: " + list);

		System.out.println("List to Set Conversion : ");
		List<String> list2 = List.of("One", "Two", "One", "Four"); 
		LinkedHashSet<String> set2 = new LinkedHashSet<>(list2); 
		System.out.println("Converted LinkedHashSet: " + set2);
	}
}