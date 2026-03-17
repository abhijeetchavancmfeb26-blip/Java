import java.util.*;
import java.util.stream.IntStream;

class SearchElement{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		//Integer[] arr = new Integer[5];

		int[] arr = new int[5];
		System.out.println("Enter a 5 Number");
		for(int i=0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}

		System.out.println("Enter the Number to Search: ");
		int n = sc.nextInt();

		/*List<Integer> l = Arrays.asList(arr);
		
		if(l.contains(n)){
			System.out.println("Found");
		}else{
			System.out.println("Not Found");
		}*/

		boolean c = IntStream.of(arr).anyMatch(x -> x == n);
		if(c){
			System.out.println("Found");
		}

		
		
	}
}