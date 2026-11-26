package strings;

public class CompareWithSpecialChar {
	public static void main(String[] args) {
		
	//This code is about will ignore special characters in the string and will compare
	
	String str1 ="Hello@123!";
	String str2 ="hello123";
    str1 = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
	str2 = str2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

	if (str1.equals(str2)) {
	    System.out.println("Strings are equal (ignoring special characters and case).");
	} else {
	    System.out.println("Strings are not equal.");
	}


}
}
