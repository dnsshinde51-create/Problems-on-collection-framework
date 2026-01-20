package list_set;

import java.util.ArrayList;
import java.util.TreeSet;

//Convest tree set to arrays list

public class QQ_14 {
	
	public static void main(String[] args) {
		
		TreeSet<Integer> num = new TreeSet<Integer>();
		
		num.add(44);
		num.add(45);
		num.add(46);
		num.add(47);
		num.add(48);
		
		ArrayList<Integer> arr = new ArrayList<Integer>(num);
		
		System.out.println(arr);
	}

}
