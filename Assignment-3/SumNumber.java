import java.util.*;
class SumNumber{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number :");
		int a = sc.nextInt();
		System.out.println("Enter Second number :");
		int b = sc.nextInt();
		
		int sum = sumOfTwoNumbers(a,b);
		System.out.println("The Sum of "+a+" and "+b+ " is " +sum);

		int sm = new SumNumber().sumOfTwoNumber2(a,b);
		System.out.println("The Sum of "+a+" and "+b+ " is " +sm);
		
	}
	
	static int sumOfTwoNumbers(int a, int b){
		return a+b;
	}
	
	int sumOfTwoNumber2(int a, int b){
		return a+b;
	}

}