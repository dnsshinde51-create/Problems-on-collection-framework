package list_set;

import java.util.LinkedHashSet;

//Remove duplicates from an array using LinkedHashSet

public class QQ7 {
	
	public static void main(String[] args) {
		
		int[] num = {10,20,30,40,40,40,50,60,70,90,90};
		
		LinkedHashSet<Integer> number = new LinkedHashSet<Integer>();
		
		for (Integer i : num) {
		 number.add(i);
			
		}
		System.out.println(number);
		}

}
