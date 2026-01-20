package list_set;

import java.util.HashSet;

// Iterate HashSet using enhanced for loop

public class QQ5 {
	
	public static void main(String[] args) {
		
		HashSet<Integer> num = new HashSet<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(10);
		
		//Not maintainng the index order or insertion order beoz it is set
		
		for (Integer i : num) {
			System.out.println(i);
			
		}
	}

}
