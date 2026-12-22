package placement;
import java.util.Scanner;
public class DNAstorage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t>0) {
			int n=sc.nextInt();
			String s=sc.next();
			char c[]=s.toCharArray();
			for(int i=0;i<n;i=i+2) {
				if(c[i]=='0' && c[i+1]=='0') {
					System.out.print("A");
				}
				else if(c[i]=='0' && c[i+1]==1) {
					System.out.print("T");
				}
				else if(c[i]=='1' && c[i+1]=='0') {
					System.out.print("C");
				}
				else {
					System.out.print("G");
				}
			}
			System.out.println();
			t--;
		}

	}

}
