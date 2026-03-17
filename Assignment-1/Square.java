import java.util.*;
class Square{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a square side");
	int side=sc.nextInt();
	int area = side * side;
	System.out.println("Area of Square : "+area);	
}
}