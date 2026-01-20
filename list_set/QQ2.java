package list_set;

import java.util.HashSet;

//duplicates not allowed in Hashset demonstastre

public class QQ2 {
	
	public static void main(String[] args) {
		
		HashSet<Integer> num = new HashSet<Integer>();
		num.add(44);
		num.add(74);
		num.add(44); //duplicates not allowed
		num.size();
		
		System.out.println(num);

		System.out.println(num.size());
		
	}

}
