import java.util.*;
class ArrayString{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String[] arr = new String[4];
		System.out.println("Enter a 4 Name");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.next();
		}
		System.out.println("\n Names");
		for(String a: arr){
			System.out.println(a);
		}
	}
}