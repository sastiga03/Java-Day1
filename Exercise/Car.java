package Exercise;

public class Car {
	String brand;
	int model;
	double price;
	void display() {
		System.out.println("Car brand:"+brand);
		System.out.println("Car model:"+model);
		System.out.println("Car price:"+price);
		System.out.println(" ");
	}
	public static void main(String[] args) {
		Car c=new Car();
		c.brand="BMW";
		c.model=12;
		c.price=120000;
		c.display();
		Car c1=new Car();
		c.brand="Audi";
		c.model=10;
		c.price=150000;
		c.display();
		Car c2=new Car();
		c.brand="Woltswagon";
		c.model=22;
		c.price=200000;
		c.display();
		Car c3=new Car();
		c.brand="Benz";
		c.model=11;
		c.price=2020000;
		c.display();
		Car c4=new Car();
		c.brand="Toyato";
		c.model=9;
		c.price=3520000;
		c.display();
		
	}
}
