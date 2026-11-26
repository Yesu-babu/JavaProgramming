package strings;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter input string");
		String input=sc.nextLine();
		sc.close();
	   String reversed=new StringBuilder(input).reverse().toString();
	   if(input.equalsIgnoreCase(reversed)) {
		   System.out.println("Given string is palindrome");
	   }
	   else {
		   System.out.println("Given string is not palindrome");
	   }
	
	
	}

}
