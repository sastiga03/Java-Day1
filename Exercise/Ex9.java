package Exercise;
import java.util.*;
public class Ex9 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Salary:");
		double basicSalary=sc.nextDouble();
		double hra=basicSalary*0.2;
		double da=basicSalary*0.1;
		double tax=basicSalary*0.05;
		 double netSalary = basicSalary + hra + da - tax;
		 System.out.println("\n----- Salary Slip -----");
	        System.out.println("Basic Salary : " + basicSalary);
	        System.out.println("HRA (20%)    : " + hra);
	        System.out.println("DA (10%)     : " + da);
	        System.out.println("Tax (5%)     : " + tax);
	        System.out.println("Net Salary   : " + netSalary);
	}
}
