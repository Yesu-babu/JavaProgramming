package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class Findfrequencyusingcollections {
public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<>(Arrays.asList(10,2,1,100,1));
	Map<Integer,Integer> frequency=new LinkedHashMap<>();
	for(int n:list) {
		frequency.put(n,frequency.getOrDefault(n,0)+1);
	}
	System.out.println(frequency);
}
}
