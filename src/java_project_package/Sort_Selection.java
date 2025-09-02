package java_project_package;

public class Sort_Selection {

	public static void main(String[] args) {

int numbers[]= {12,22,45,77,1,4};
int size=numbers.length;
int minimumIndex;
int temp;
System.out.println("The array before sorting is:");
for (int i=0; i<numbers.length;i++) {
	System.out.print(numbers[i]+" ");
}
System.out.println();
System.out.println();
System.out.print("Below are each iterations of the Selection Sort process:");
for(int i=0;i<size-1;i++) {
	minimumIndex=i;
	for (int j=i+1;j<size;j++) {
		if(numbers[j]<numbers[minimumIndex]) {
			minimumIndex=j;
		}
	}
		if (minimumIndex !=i) {
		temp = numbers[minimumIndex];
		numbers[minimumIndex] = numbers[i];
		numbers[i] = temp;
}
		System.out.println();
		for (int i1=0; i1<size; i1++) {
			System.out.print(numbers[i1]+" ");
		}
}
System.out.println();
System.out.println();
System.out.println("The selection sorted final array is:");
for (int i=0; i<size; i++) {
	System.out.print(numbers[i]+" ");
}
	}
}