package arrays;
public class SecondLargestnumber {
public static void main(String[] args) {
	int[] arr= {10,5,50,70,12,0,90};
	int firstL=Integer.MIN_VALUE;
	int secondL=Integer.MIN_VALUE;
	for(int n:arr) 
	{
		if(n>firstL) {
			secondL=firstL;
			firstL=n;
		}
		else if(n>secondL&&n!=firstL){
			secondL=n;
		}
	}
	System.out.println("Second largest number:"+secondL);
}
}

