package arrays;

import java.util.*;
import java.util.Arrays;

public class commonnumusingcollections {
	public static void main(String[] args) {
	ArrayList<Integer> first=new ArrayList<>(Arrays.asList(10,2,1,100));
	ArrayList<Integer> second=new ArrayList<>(Arrays.asList(10,2,1,100,40));
	Set<Integer> common=new LinkedHashSet<>(first);
	common.retainAll(second);
	System.out.println("Common numnbers: "+common);
}
}
