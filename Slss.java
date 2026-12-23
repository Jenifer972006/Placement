package placement;

import java.util.Scanner;

public class Slss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int  largest=Integer.MIN_VALUE;
		int  secondLargest=Integer.MIN_VALUE;
		int  smallest=Integer.MAX_VALUE;
		int  secondSmallest=Integer.MAX_VALUE;
		
		for(int i=0;i<n;i++) {
			if(a[i]>largest) {
				secondLargest=largest;
				largest=a[i];
			}
			else if(a[i]>secondLargest && a[i]!=largest) {
				secondLargest=a[i];
			}
			if(a[i]<smallest) {
				secondSmallest=smallest;
				smallest=a[i];
			}
			else if(a[i]<secondSmallest && a[i]!=smallest) {
				secondSmallest=a[i];
			}
		}
		if(secondLargest==Integer.MIN_VALUE || 
		   secondSmallest==Integer.MAX_VALUE){
			System.out.println("Not exist");
		}
		else {
			System.out.println("SecondLargest:"+secondLargest);
			System.out.println("SecondSmallest:"+secondSmallest);
			
		}
	}

}
