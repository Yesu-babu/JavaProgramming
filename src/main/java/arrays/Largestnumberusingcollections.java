package arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Largestnumberusingcollections {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(10,20,2,5,100);
		int largestnum=Collections.max(list);
		System.out.println("Largest number:"+largestnum);
	}

}
