package placement;
import java.util.Scanner;
public class Salary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter the basic Salary:");
        double basic=sc.nextDouble();
        double hra=basic*20/100;
        double da=basic*10/100;
        double gross=basic+hra+da;
        System.out.println("Basic Salary:"+basic);
        System.out.println("HRA:"+hra);
        System.out.println("DA:"+da);
        System.out.println("Gross Salary:"+gross);

	}

}
