package list_set;

import java.util.LinkedHashSet;

//Store elements and maintain insertion orde

public class QQ6 {
	
	public static void main(String[] args) {
		
		LinkedHashSet<Integer> num = new LinkedHashSet<Integer>();
		
		num.add(10);
		num.add(30);
		num.add(20);
		num.add(10);
		num.add(40);
		num.add(50);
		
		//so Linkedhashset maintains the insertion order but duplicates not allowed
		
		System.out.println(num);
	}

}
