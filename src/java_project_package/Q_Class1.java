package java_project_package;

public class Q_Class1 {
	int value;
	String name;
	
	public Q_Class1() {
		System.out.println("This is related to default constructor.");
	}
	public Q_Class1(String name1) {
		System.out.print("This is a constructor with a single parameter, ");
		name=name1;
		
	}
	public Q_Class1(int value1, String name2) {
		System.out.print("This is a constructor with multiple parameters, ");
		name=name2;
		value=value1;
	}
}

