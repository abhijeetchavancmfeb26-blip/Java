import java.util.*;
class Category{
	void checkAgeCategory(int age){
		if(age<18){
			System.out.println("you ara an Minor");
		}else if(age>=18 && age<=50){
			System.out.println("you ara an Adult");
		}else{
			System.out.println("you ara an Senior Citizen");
		}
	}
}
class AgeChecker{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		Category c = new Category();
		c.checkAgeCategory(age);
	}
}