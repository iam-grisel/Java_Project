package java_project_package;

public class Sort_Insertion {

	public static void main(String[] args) {
int numbers[]= {3,8,2,5,4,1};
System.out.println("The array before sorting is:");
for (int num:numbers) {
System.out.print(num+" ");
}
System.out.println();

for (int i=1; i<numbers.length;i++) {
	int key=numbers[i];
	int j=i-1;
	while (j>=0 && numbers[j]>key) {
		numbers[j+1]=numbers[j];
		j=j-1;
	}
numbers[j+1]=key;
}
System.out.println();
System.out.println();
System.out.println("The sorted final array is below:");
	for (int i=0; i<numbers.length; i++) {
		System.out.print(numbers[i]+" ");
	}
}

}
