package Exercise;
import java.util.*;
public class Ex8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the Mark1:");
		 int s1 =sc.nextInt();
		 
		 System.out.println("Enter the Mark2:");
		 int s2 =sc.nextInt();
		 
		 System.out.println("Enter the Mark3:");
		 int s3 =sc.nextInt();
		 
		 System.out.println("Enter the Mark4:");
		 int s4 =sc.nextInt();
		 
		 System.out.println("Enter the Mark5:");
		 int s5 =sc.nextInt();
		 
		int totalmarks=s1+s2+s3+s4+s5;
		double avg=(totalmarks/5.0);
		double percentage=(totalmarks/500.0)*100;
		System.out.println(totalmarks);
		
		System.out.println(avg);
		System.out.println(percentage);
	}

}
