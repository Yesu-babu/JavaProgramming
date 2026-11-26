package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class secondLargestusingcollections {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>(Arrays.asList(10,50,30,0,-8));
		Collections.sort(list);
		System.out.println("Second largest:"+list.get(list.size()-2));
	}

}
