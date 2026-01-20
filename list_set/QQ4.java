package list_set;

import java.util.HashSet;

//Remove an element from hashset

public class QQ4 {
	
	public static void main(String[] args) {
		
		HashSet<Integer> num = new HashSet<Integer>();
		
		num.add(10);
		num.add(20);
		
		System.out.println(num.remove(10));
	}

}
