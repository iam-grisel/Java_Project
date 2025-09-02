package java_project_package;

public class CallDriftCar {

	static String Height="1 metre.";
	public static void main(String[] args) {
		Car.driftCar();
		System.out.println("Drifted distance is "+Car.driftlength+" meters.");
		carJump();
		System.out.println("The height is "+Height);
	}
	public static void carJump() {
		System.out.println("");
		System.out.println("I jumped with the car.");
	}

}
