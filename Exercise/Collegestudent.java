package Exercise;

public class Collegestudent {
	int id;
	String name;
	
	Collegestudent(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("Student id :"+id);
		System.out.println("studentName :"+name);
		System.out.println(" ");
	}
	public static void main(String[] args) {
		Collegestudent s1=new Collegestudent(151,"Sastiga");
		s1.display();
		
		Collegestudent s2=new Collegestudent(118,"Harshini");
		s2.display();
		
		Collegestudent s3=new Collegestudent(125,"Kavin");
		s3.display();
	}
}
