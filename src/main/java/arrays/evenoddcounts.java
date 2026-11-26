package arrays;

public class evenoddcounts {
	public static void main(String[] args) {
		int[] arr= {10,3,7,4,9,10,33};
		int evencount = 0,oddcount=0;
		for(int n:arr)
		{
			if(n%2==0) {
				
				evencount++;
			}
			else {
				oddcount++;
			}
		}
		System.out.println("Total even numbers count:"+evencount);
		System.out.println("Total odd numbers count:"+oddcount);
	}

}
