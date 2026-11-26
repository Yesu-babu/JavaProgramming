package strings;

public class Compare2strings {
	public static void main(String[] args) {
		String s1="Yesubabu";
		String s2="yesubabu";
		if(s1.equalsIgnoreCase(s2)) {
			System.out.println("Two strings are equal");
		}
		else {
			System.out.println("Two strings are not equal");
		}
	}

}
