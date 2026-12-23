package placement;
import java.util.Scanner;
public class Simpleinterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter principle amount:");
        double principle=sc.nextDouble();
        System.out.println("Enter interest amount:");
        double interest=sc.nextDouble();
        System.out.println("Enter time:");
        double time=sc.nextDouble();
        double si=(principle*interest*time)/100;
        System.out.println("Simple interest is:"+si);

	}

}
