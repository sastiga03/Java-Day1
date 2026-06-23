package Exercise;

public class Ex18 {

    public static void main(String[] args) {

        Student18 s = new Student18();
        s.setId(101);
        s.setname("Sastiga");
        s.setdept("CSE");
        System.out.println("Student ID: " + s.getId());
        System.out.println("Student Name: " + s.getname());
        System.out.println("Department: " + s.getdept());
    }
}