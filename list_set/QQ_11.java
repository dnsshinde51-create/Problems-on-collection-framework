package list_set;

import java.util.TreeSet;

//Remove duplicate elements using TreeSet

public class QQ_11 {
	
	public static void main(String[] args) {
		
		TreeSet<Integer> num = new TreeSet<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(10);
		
		//Duplicates are not allowed in treeset (Set)
		
		System.out.println(num);
	}

}
