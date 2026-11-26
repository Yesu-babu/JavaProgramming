package arrays;

public class smallestnumberinarray {
	public static void main(String[] args) {
	int[] arr= {1,5,9,-2,39,150};
	int smallest=arr[0];
	for(int n:arr) {
		if(n<smallest) {
			smallest=n;
		}
	}
	System.out.println("smallest number in the array:"+smallest);
	
	}
}
