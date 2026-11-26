package arrays;

public class commonnumbersinarray {
public static void main(String[] args) {
	int[] a= {10,20,4,100};
	int[] b= {5,6,3,4,100};
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<b.length;j++) {
			if(a[i]==b[j]) {
				System.out.print(a[i]+" ");
				break;
			}
		}
	}
}
}
