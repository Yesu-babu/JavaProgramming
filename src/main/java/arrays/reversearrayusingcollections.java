package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class reversearrayusingcollections {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>(Arrays.asList(10,4,5,70,14,18));
		Collections.reverse(list);
		System.out.println(list);
	}

}
