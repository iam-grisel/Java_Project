package java_project_package;

public class Q_Constructors {

	public static void main(String[] args) {
		
	Q_Class1 obj1 = new Q_Class1();
	Q_Class1 obj2 = new Q_Class1("Shashi");
	System.out.println("and the parameter is the name "+obj2.name+".");
	Q_Class1 obj3 = new Q_Class1(22, "Ramu");
	System.out.println("and the parameters are "+obj3.name+" and "+obj3.value+".");
	
	
	}
}

