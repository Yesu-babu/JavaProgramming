package arrays;

public class LargestnumberinArray {
	public static void main(String[] args) {
		int[] arr= {30,10,10};
		int max=arr[0];
		for(int n:arr) {
			if(n>max) {
				max=n;
			}
		}
		System.out.println("Largest number:"+max);
	}

}
