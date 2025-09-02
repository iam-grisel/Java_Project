package java_project_package;

import java.util.Arrays;

public class Sort_Bubble {

	public static void main(String[] args) {
int[] Numbers= {12,22,45,77,1,4};
int length=Numbers.length; //Or use length=6 as the no. of elements are 6 and indexes of the array are 0 to 5.
int temp;
System.out.println("Array before the bubble sorting:");
System.out.println(Arrays.toString(Numbers));
System.out.println();
method();
for(int i=0;i<Numbers.length-1;i++) {
	for(int j=0;j<length-i-1;j++) {
/*We give "j<length-i-1" in the above inner 'for' loop, because
the largest unsorted element "bubbles up" to its correct position at the end of the array.
After the first pass, the largest element is in its correct position;
after the second pass, the second-largest is correctly placed, and so on.

Therefore, after i passes, the last i elements are already sorted and
do not need to be compared again.
By reducing the inner loop's range with j < Numbers.length - i - 1,
we avoid unnecessary comparisons with these sorted elements.

The outer loop is responsible for the iterations and inner loop do the comparison of adjacent values.
*/
		if (Numbers[j]>Numbers[j+1]) {
			temp=Numbers[j];
			Numbers[j]=Numbers[j+1];
			Numbers[j+1]=temp;
		}
//The above if condition is responsible for the swapping of adjacent values in the array.
}
	System.out.println();
	for (int i1=0;i1<length;i1++)
	{
		System.out.print(Numbers[i1]+" ");
	}
}
System.out.println();
System.out.println();
System.out.println("The bubble sorted final array is below:");
	for (int i=0;i<length;i++) {
		System.out.print(Numbers[i]+" ");
	}

}
	public static void method(){
		System.out.print("Below are each iterations of the Bubble Sort process:");
	}
}

