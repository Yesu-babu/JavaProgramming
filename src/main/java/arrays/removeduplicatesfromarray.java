package arrays;

public class removeduplicatesfromarray {
	public static void main(String[] args) {
		int[] arr= {10,10,20,30,1,2,120};
		int[] unique=new int[arr.length];
		int uniqueCount=0;
		for(int n:arr) 
		{
			boolean found=false;
			for(int value:unique) {
				if(value==n) {
					found=true;
					break;
				}
			}
			if(!found) {
				unique[uniqueCount]=n;
				uniqueCount++;
			}
		}
		for(int i=0;i<uniqueCount;i++) {
			System.out.print(unique[i]+" ");
		}
		
		
	}

}
