package Exercise;

public class Employee {
	int empId;
	String empName;
	double salary;
	void display() {
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Name:"+empName);
		System.out.println("Employee Salary:"+salary);
		
	}
	public static void main(String[] args) {
		Employee emp1=new Employee();
		emp1.empId=101;
		emp1.empName="Sastiga";
		emp1.salary=200000;
		emp1.display();
		
	}
}
