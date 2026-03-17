import java.util.*;
class Table{
	
	void printMultiplcationTable(int n){
		for(int i = 1; i<=10; i++){
			System.out.println(n+ " * " +i+ " = " +n*i);
		}
	}

}
class MultiplcationTable{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		
		Table t = new Table();
		t.printMultiplcationTable(n);
		
	}
}