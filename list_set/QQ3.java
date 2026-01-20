package list_set;

import java.util.HashSet;

//Check whether the element exist in the hashset or not

public class QQ3 {
	
	public static void main(String[] args) {
		
		HashSet<String> name = new  HashSet<String>();
		
		name.add("Java");
		name.add("Python");
		
		System.out.println(name.contains("Java"));
	}
	
	

}
