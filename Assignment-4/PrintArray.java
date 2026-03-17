import java.util.*;
class PrintArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter a 5 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		System.out.print("Array Elements are : ");
		for(int a: arr){
			System.out.print(a+" ");
		}

	}
}