package java_project_package;

import java.util.Arrays;

public class ArrayIntro {

	public static void main(String[] args) {
// Array Initialize Syntax (with size and 'new' keyword): Datatype[] ArrayName = new Datatype[Size];
//		int[]ArrayNumber=new int[5];
//		ArrayNumber[0]=1;
//		ArrayNumber[1]=2;
//		ArrayNumber[2]=3;
//		ArrayNumber[3]=4;
//		ArrayNumber[4]=5;
//		System.out.println("The second value in 'ArrayNumber' is "+ArrayNumber[1]);
//		System.out.println("The array length is "+ArrayNumber.length);
//		System.out.println();
//		
//	Array Initialize Syntax (without size and without 'new' keyword): Datatype[] ArrayName = {values with comma separated};	
//		String[] ArrayString= {"Joseph","Gokul","Dharman","Sreerag","Maly","Kutty","Adnan","Sooraj"};
//		System.out.println("The third value in 'ArrayString' is "+ArrayString[2]);
//		System.out.println("The array length is "+ArrayString.length);
//		System.out.println();
//		
// Array Initialize Syntax (without size and with 'new' keyword): Datatype[] ArrayName = new Datatype[]{values with comma separated};	
//		double[] ArrayDouble= new double[] {1.1,2.2,3.2,4.4,5.5,6.6};
//		System.out.println("The fourth value in 'ArrayDouble' is "+ArrayDouble[3]);
//		System.out.println("The array length is "+ArrayDouble.length);
//		System.out.println();
		
		
// 2D or Matrix Array Initialize Syntax: Datatype[][] ArrayName= new Datatype[Row Size][Column Size];
		int[][]Array2D= new int[2][3];
		Array2D[0][0]= 00;
		Array2D[0][1]= 01;
		Array2D[0][2]= 02;
		Array2D[1][0]= 10;
		Array2D[1][1]= 11;
		Array2D[1][2]= 12;
		System.out.println("The values of the array is "+Arrays.deepToString(Array2D));	}

}
