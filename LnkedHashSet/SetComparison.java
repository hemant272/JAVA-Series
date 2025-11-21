import java.util.*;
class SetComparison 
{
	public static void main(String [] args)
	{
		HashSet<String> hashSet  = new HashSet<>();
		TreeSet<String> treeSet  = new treeSet<>();
		LinkedHashSet<String> linkedhashSet  = new LinkedHashSet<>();

		List<String> names = List.of("Zoe","Alex","John","Zoe","Bob");

		hashSet.addAll(names);
		treeSet.addAll(names);
		linkedhashSet.addAll(names);

		System.out.println("HashSet (No order): " + hashSet); 
        System.out.println("LinkedHashSet (Insertion order): " + linkedHashSet); 
        System.out.println("TreeSet (Sorted order): " + treeSet);
	}
}