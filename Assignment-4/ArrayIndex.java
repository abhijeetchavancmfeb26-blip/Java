import java.util.*;

class ArrayIndex{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		int[] arr = new int[5];
		System.out.println("Enter a 5 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter the Number to Search: ");
		int t = sc.nextInt();
		
		int i = Arrays.binarySearch(arr,t);
		
		System.out.println("The Nummber "+t+ " is found at index "+i);
	}
}