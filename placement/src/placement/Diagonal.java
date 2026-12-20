package placement;
import java.util.Scanner;
public class Diagonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[][]=new int[n][n];
		for (int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		int sum=0;
		
		for(int i=0;i<n;i++) {
			sum+=a[i][n-1-i];
		}
		System.out.println("Diagonal sum:"+sum);

	}

}
