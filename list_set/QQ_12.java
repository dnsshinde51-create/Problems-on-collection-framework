package list_set;

import java.util.TreeSet;

// Find smallest and largest element in TreeSet

public class QQ_12 {
	
	public static void main(String[] args) {
		
		TreeSet<Integer> num = new TreeSet<Integer>();
		num.add(10);
		num.add(20);
		num.add(10);
		num.add(10);
		num.add(10);
		num.add(70);
		
		System.out.println("Smallest " + num.first());
		System.out.println("largext " + num.last());
		
	}

}
