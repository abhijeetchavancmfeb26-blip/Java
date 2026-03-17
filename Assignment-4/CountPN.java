import java.util.*;

class CountPN{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[6];
		System.out.println("Enter a 6 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		int p=0, n=0;
		for(int a:arr){
			if(a>0){p++;}
			else if(a<0){n++;}
		}
		System.out.println("Positive Number: "+p);
		System.out.println("Negative Number: "+n);
		
	}
}