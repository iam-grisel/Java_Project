package java_project_package;

public class Method_Overloading {

	public static void main(String[] args) {
		
	String name = newMethod("Ramu");
	System.out.println("The name is "+name);
	
	String value = newMethod("10","2");
	System.out.println("The value is "+value+".");
	
	Method_Overloading obj1= new Method_Overloading();
	int result = obj1.newMethod(1,2,3);
	System.out.println("The result is "+result);
	String data1 = obj1.newMethod(5, 7, "is the result.");
	System.out.println("The value "+data1);
	String data2 = obj1.newMethod("Ravi", 2, 5);
	System.out.println("The name is "+data2);
	String data3 = obj1.newMethod("Soman", 3, 4);
	System.out.println("The name is "+data3);
	
	}

		public static String newMethod(String name) {
			return name;
			
	}
		
		public static String newMethod(String a, String b) {
			return a+","+b;
			
	}
		public static int newMethod(int c,int d) {
			return c+d;
			
		}
		public int newMethod(int e,int f, int g) {
			return e+f+g;
			
		}
		public String newMethod(int h, int i, String j) {
			return h+i+" "+j;
		}
		public String newMethod(String h, int i, int j) {
			return h+" "+i+j;
		}
		public String newMethod(int i, String h, int j) {
			return i+j+" "+h;
		}
	
}
