package java_project_package;

public class Bike1 {//class named "Bike1"

	
	String bikemodel;//non-static variable a.k.a instance variable
	int speed;//non-static variable a.k.a instance variable
	
	public static void main(String[] args) {

	Bike1 object1= new Bike1();//The object syntax
	Bike1 object2= new Bike1();//The object syntax
	object1.rideBike();//Calling non-static method "rideBike()"
	object1.bikemodel="Apache";//Giving object-value to the non-static variable "bikeModel"
	System.out.println("Bike Model is "+object1.bikemodel);
	object2.raceBike();
	object2.speed=200;
	System.out.println("Bike speed is "+object2.speed);
	}
	
public void rideBike() {//Non-static method "rideBike()" and contents inside that method
	System.out.println("Riding Bike");
}

public void raceBike() {//Non-static method "raceBike()" and contents inside that method
	System.out.println("Racing Bike");
}
}
