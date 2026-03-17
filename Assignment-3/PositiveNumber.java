import java.util.*;
class PositiveNumber{
	public static void main(String[] args){
		askForPositiveNumber();
	}

	static void askForPositiveNumber(){
		int n;
		Scanner sc = new Scanner(System.in);
		do{
			System.out.println("Enter a positive Number :");
			n=sc.nextInt();
		}while(n<=0);
		System.out.println("You entered a positive Number :" +n);
	}
}
	