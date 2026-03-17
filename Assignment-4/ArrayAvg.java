import java.util.*;

class ArrayAvg{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter a 5 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		int sum =0;
		for(int a:arr){
			sum = sum + a;
		}
		float f = (float)sum/arr.length;
		System.out.println("The average of the number is : "+f);
	}
}