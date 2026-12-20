package placement;
import java.util.Scanner;
public class Inverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++){
				a[i][j]=sc.nextInt();
			}
		}
		int det=a[0][0]*a[1][1]-a[0][1]*a[1][0];
		if(det==0) {
			System.out.println("not exist");
		}
		else {
			System.out.println("Inverse exist");
			System.out.printf("%.2f",(double)a[1][1]/det);
			System.out.printf("%.2e%n",(double)-a[0][1]/det);
			System.out.printf("%.2f",(double)-a[1][0]/det);
			System.out.printf("%.2f%n",(double) a[0][0]/det);
			
		}

	}

}
