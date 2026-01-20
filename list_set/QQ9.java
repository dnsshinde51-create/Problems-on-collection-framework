package list_set;

import java.util.Iterator;
import java.util.LinkedHashSet;

// Iterate LinkedHashSet using Iterator

public class QQ9 {
	
	public static void main(String[] args) {
		
		LinkedHashSet<Integer> num = new LinkedHashSet<Integer>(); 
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		Iterator<Integer> it = num.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
			
		}
	}

}
