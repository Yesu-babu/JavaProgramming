package arrays;

public class FindtheFrequenciesonnumberinarray {
public static void main(String[] args) {
	int[] arr= {10,3,45,80,5,0,5};
	for(int i=0;i<arr.length;i++) {
		boolean alreadycounted=false;
		for(int k=0;k<i;k++) {
			if(arr[i]==arr[k]) {
				alreadycounted=true;
				break;
			}
		}
		if(alreadycounted)
			continue;
		int count=0;
				for(int j=0;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						count++;
					}
				}
				System.out.print(arr[i]+"-"+count+" ");
		
	}
}
}
