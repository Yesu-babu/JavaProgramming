package strings;

import java.util.Scanner;

public class CharOccurance {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter input string value:");
		String input=sc.nextLine();
		System.out.println("Enter the character that need to check how many occurances in the string");
		char target=sc.next().charAt(0);
		sc.close();
		int count=0;
		for(int i=0;i<input.length();i++)
		{
			if(input.charAt(i)==target) {
				count++;
			}
		}
		System.out.println("The character "+target+" appears "+count+"times in the given string");
	}

}
