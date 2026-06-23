package Exercise;

public class Employeee {
	    int id;
	    String name;

	    Employeee() {
	        id = 0;
	        name = "Unknown";
	    }

	    
	    Employeee(int i) {
	        id = i;
	        name = "Not Assigned";
	    }

	    
	    Employeee(int i, String n) {
	        id = i;
	        name = n;
	    }

	   
	    void display() {
	        System.out.println("Employee ID: " + id);
	        System.out.println("Employee Name: " + name);
	        System.out.println();
	    }

	    public static void main(String[] args) {

	       
	        Employeee e1 = new Employeee();

	      
	        Employeee e2 = new Employeee(101);

	       
	        Employeee e3 = new Employeee(102, "Sastiga");

	        // Displaying details
	        e1.display();
	        e2.display();
	        e3.display();
	    }
	}
