package list_set;

import java.util.TreeSet;

//Iterate TreeSet

public class QQ_13 {
	
	public static void main(String[] args) {
		
		TreeSet<Integer> num = new TreeSet<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		for (Integer i : num) {
			System.out.println(i);
			
		}
		
		
	}

}
