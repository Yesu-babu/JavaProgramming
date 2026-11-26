package arrays;

public class Duplicateelementsinarray {
	public static void main(String[] args) {
		int[] arr= {10,4,0,10,50,21,50};
		for(int i=0;i<arr.length;i++) 
		{
			boolean alreadyprinted=false;
			for(int k=0;k<i;k++) {
				if(arr[i]==arr[k]) {
					alreadyprinted=true;
					break;
				}
			}
			if(alreadyprinted) {
				continue;
			}
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println("Duplicate: "+arr[i]+" ");
					break;
				}
			}
		}
	}

}
