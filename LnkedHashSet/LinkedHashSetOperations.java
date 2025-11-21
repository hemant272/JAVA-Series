import java.util.*; 
 
class LinkedHashSetOperations { 
    public static void main(String[] args) { 
        LinkedHashSet<String> set1 = new LinkedHashSet<>(List.of("A", "B", "C", "D")); 
        LinkedHashSet<String> set2 = new LinkedHashSet<>(List.of("C", "D", "E", "F")); 
 
        // Union 
        LinkedHashSet<String> union = new LinkedHashSet<>(set1); 
        union.addAll(set2); 
        System.out.println("Union: " + union);  // [A, B, C, D, E, F] 
 
        // Intersection 
        LinkedHashSet<String> intersection = new LinkedHashSet<>(set1); 
        intersection.retainAll(set2); 
        System.out.println("Intersection: " + intersection);  // [C, D] 
 
        // Difference 
 
        LinkedHashSet<String> difference = new LinkedHashSet<>(set1); 
        difference.removeAll(set2); 
        System.out.println("Difference (set1 - set2): " + difference);  // [A, B] 
    } 
} 