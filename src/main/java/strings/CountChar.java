package strings;

import java.util.HashMap;

public class CountChar {
	
	//find the each characters count in a string value
	public static void main(String[] args) {
		String input="Apple";
		input=input.toLowerCase();
		HashMap<Character, Integer> freqMap= new HashMap<>();
		for(char ch:input.toCharArray()) {
			freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
		}
		System.out.println("Character frequencies:");
		for(char ch:freqMap.keySet()) {
			System.out.print(ch+":"+freqMap.get(ch)+" ");
		}
		}
		
	}


