package Exercise;

public class Stud {
	int id;
	String name;
	void setdata(int id,String name) {
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("Stud id:"+ id);
		System.out.println("Stud name:"+name);
	}
	public static void main(String[] args) {
		Stud s1=new Stud();
		s1.setdata(151, "Sastiga");
		s1.display();
	}
}
