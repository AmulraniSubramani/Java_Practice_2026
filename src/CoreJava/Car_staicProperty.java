package CoreJava;

public class Car_staicProperty {

	
	// class vaiable
	String carName;
	int price;
	String color;
	static int wheels=4;
	public static void main(String[] args) {
		//creatin object for class
		Car_staicProperty car = new Car_staicProperty();
		car.carName="Audi";
		car.price=80;
		car.color="black";
		
		Car_staicProperty car1 = new Car_staicProperty();
		car1.carName="BMW";
		car1.price=90;
		car1.color="white";
		
		Car_staicProperty car2 = new Car_staicProperty();
		car2.carName="KIA";
		car2.price=50;
		car2.color="silver";
		
		System.out.println(car.carName + " " + car.price + "" + car.color + Car_staicProperty.wheels);
		System.out.println(car1.carName + " " + car1.price + "" + car1.color+ Car_staicProperty.wheels);
		System.out.println(car2.carName + " " + car2.price + "" + car2.color+ Car_staicProperty.wheels);
	}
}

