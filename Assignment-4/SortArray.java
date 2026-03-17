import java.util.*;

class SortArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[6];
		System.out.println("Enter a 6 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		Arrays.sort(arr);
		System.out.print("Sorted Array: ");
		for(int a: arr){
			System.out.print(a+" ");
		}
	}
}