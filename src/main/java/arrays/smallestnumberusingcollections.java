package arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class smallestnumberusingcollections {
	public static void main(String[] args) {
		List<Integer> arr=Arrays.asList(10,4,7,3,81);
		int smallest=Collections.min(arr);
		System.out.println("Smallest number in the list of array:"+smallest);
	}

}
