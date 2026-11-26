package arrays;

public class reverseanarrayelements {
	public static void main(String[] args) {
		int[] arr= {10,340,-1,4,0};
		System.out.println(arr.length);
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
	}

}
