import java.util.*;
class Sum{
	
	void calculateSum(int n){
		int nSum = 0;
		for(int i = 1; i<=n; i++){
			nSum += i;
		}
		System.out.println("The sum of Number From 1 to "+n+ " is: "+nSum);
	}

}
class SumNumberN{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		
		Sum s = new Sum();
		s.calculateSum(n);
		
	}
}