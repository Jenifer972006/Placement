package placement;
import java.util.Scanner;
public class Mark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter mark1:");
        int mark1=sc.nextInt();
        System.out.println("Enter mark2:");
        int mark2=sc.nextInt();
        System.out.println("Enter mark3:");
        int mark3=sc.nextInt();
        System.out.println("Enter mark4:");
        int mark4=sc.nextInt();
        System.out.println("Enter mark5:");
        int mark5=sc.nextInt();
        int total=mark1+mark2+mark3+mark4+mark5;
        double avg=total/5.0;
        double percentage=(total/500.0)*100;
        System.out.println("Total marks:"+total);
        System.out.println("Average:"+avg);
        System.out.println("Percentage:"+percentage);


	}

}
