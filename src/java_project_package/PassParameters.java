package java_project_package;

public class PassParameters {
	public void findDifference() {
		int a=200;
		int b=300;
		int difference = b-a;
		System.out.println("The difference is "+difference+".");
	}
	public void sum(int x, int y) {
		int sum=x+y;
		System.out.println("The sum is "+sum+".");
		
	}
	public static void fullName(String firstName, String lastName) {
		String name=firstName+" "+lastName;
		System.out.println("His name is "+name+".");
	}
	public int multiply(int c,int d) {
		int result=c*d;
		return result;
	}
	public static String proverb(String words) {
		String quote=words;
		return quote;
	}
}

