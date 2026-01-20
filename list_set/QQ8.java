package list_set;

import java.util.LinkedHashSet;

//Check size of LinkedHashSet

public class QQ8 {
	
	public static void main(String[] args) {
		
		LinkedHashSet<Integer> number = new LinkedHashSet<Integer>();
		number.add(10);
		number.add(20);
		number.add(30);
		number.add(40);
		number.add(50);
		number.add(10);
		
		//duplicates are not allowed in linkedhashset but followes insertion order
		
		System.out.println(number.size());
		System.out.println(number);
		
		
	}

}
