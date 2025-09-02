package java_project_package;

public class CallParameters {

	public static void main(String[] args) {
PassParameters obj1=new PassParameters();
PassParameters obj2=new PassParameters();
obj1.findDifference();
obj1.sum(30, 10);
obj2.findDifference();
obj2.sum(20, 30);
PassParameters.fullName("Jesus","Christ");
int product=obj1.multiply(10, 3);
System.out.println("The product is "+product+".");
String word=PassParameters.proverb("'You shall rise with his support.'");
System.out.println("The proverb is: "+word);
	}

}
