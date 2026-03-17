import java.util.*;

class LargestInArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter a 5 Name");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		/*Arrays.sort(arr);
		System.out.println("The largest element is : "+arr[arr.length-1]);*/

		/*
		int max= 0;
		for(int i=1; i<arr.length; i++){
			max = Math.max(arr[i], arr[i-1]);
		}
		System.out.println("The largest element is : "+max);*/

		int max = Arrays.stream(arr).max().getAsInt();
		System.out.println("The largest element is : "+max);
	}
}