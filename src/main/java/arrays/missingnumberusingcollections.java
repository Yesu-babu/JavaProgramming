package arrays;

import java.util.*;

public class missingnumberusingcollections {
	public static void main(String[] args) {
		ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(1,2,3,5,6));
		int n= 6;
		int expectedsum=n * (n+1) / 2;
		int actualsum= 0;
		for(int i:arr) {
			actualsum+=i;
		}
		System.out.println("Missing number: " + (expectedsum - actualsum));
		
	}

}
