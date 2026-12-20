package placement;
import java.util.Scanner;
public class SM2darray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int[][]a=new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				a[i][j]=sc.nextInt();
				
			}
		}
		int sum=0;
		int product=1;
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				sum+=a[i][j];
				product*=a[i][j];
			}
		}
		System.out.println("Sum:"+sum);
		System.out.println("Product:"+product);
		
		

	}

}
