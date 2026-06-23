package Exercise;

public class Student {
	int studentId;
	String studentName;
	String department;
	void display() {
		System.out.println("Student id :"+studentId);
		System.out.println("studentName :"+studentName);
		System.out.println("department :"+department);
		
	}
	public static void main(String[] args) {
		Student s1=new Student();
		s1.studentId=101;
		s1.studentName="SastigaSivakumar";
		s1.department="CSE";
		s1.display();
		
		Student s2=new Student();
		s2.studentId=102;
		s2.studentName="Harshini";
		s2.department="AD";
		s2.display();
		
		Student s3=new Student();
		s3.studentId=103;
		s3.studentName="Divya";
		s3.department="ECE";
		s3.display();
	}
	
}
