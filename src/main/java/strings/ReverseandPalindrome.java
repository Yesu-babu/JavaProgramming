package strings;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class ReverseandPalindrome {
	public static void main(String[] args) throws IOException {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
       // System.out.print("Enter your name: ");
        
		//Scanner sc=new Scanner(System.in);
		System.out.println("Enter string value");
		String input = reader.readLine();
		//String input=sc.nextLine();
		//sc.close();
		String reversedstring="";
		for(int i=input.length()-1;i>=0;i--) 
		{
			reversedstring+=input.charAt(i);
			
			
		}
		System.out.println("Reversed string:"+reversedstring);
		if(input.equalsIgnoreCase(reversedstring)) {
			System.out.println("String is palindrome");
		}
		else {
			System.out.println("Entered string is not palindrome");
		}
	}

}
