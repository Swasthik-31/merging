package instancevariable;

public class Car extends Vechile {
	String companyName = "mahindra";
	String color = "white&black";
	String carname = "7x0";

	void start() {
		System.out.println("car engine is on and ready to move ");
	}

	void move() {
		System.out.println("child class");
        System.out.println("child class");
        System.out.println("updated code in f2.java");
		System.out.println(this.color);
		System.out.println(this.companyName);
		System.out.println(this.carname);
		this.start();
		System.out.println("parent class");
		System.out.println(super.color);
		System.out.println(super.companyName);

		super.start();

	}

	public static void main(String[] args) {
		Car c1 = new Car();
		c1.move();

	}

}