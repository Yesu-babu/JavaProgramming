package arrays;

import java.util.*;
import java.util.LinkedHashSet;

public class removeduplicatesusingcollections {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>(Arrays.asList(10,3,42,90,0,0,42));
		Set<Integer> unique=new LinkedHashSet<>(list);
		System.out.println("unique numbers:"+unique);
	}

}
