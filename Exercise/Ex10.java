package Exercise;
import java.util.*;
public class Ex10 {
	public static void temp(int a,int b) {
		int temp=b;
		b=a;
		a=temp;
		System.out.println("with temp method: "+a+" "+b);	
	}
	public static void withouttemp(int a,int b) {
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("without temp method: "+a+" "+b);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a :");
		int a=sc.nextInt();
		System.out.println("Enter b :");
		int b=sc.nextInt();
		temp(a,b);
		withouttemp(a,b);
		
	}
}
