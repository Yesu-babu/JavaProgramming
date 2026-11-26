package arrays;

import java.util.*;
import java.util.Arrays;

public class duplicateelementsusingcollections {
	public static void main(String[] args) {
		ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(10,4,2,19,30,10,4));
		Set<Integer> seen=new HashSet<>();
		Set<Integer> duplicates=new LinkedHashSet<>();
		for(int n:arr) 
		{
			if(!seen.add(n)) {
				duplicates.add(n);	
			}
		}
		System.out.println("Duplicates: "+duplicates);
		System.out.println("seen: "+seen);
	}

}
