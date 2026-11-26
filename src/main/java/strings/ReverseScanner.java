package strings;

import java.util.Scanner;

public class ReverseScanner {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter input string value");
	String input=sc.nextLine();
	sc.close();
    String reversed= "";
    for(int i=input.length()-1;i>=0;i--)
    {
    	reversed+=input.charAt(i);
    	
    }
    System.out.println("reversed string:"+ reversed);
}
}
