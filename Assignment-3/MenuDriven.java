import java.util.*;
class MenuDriven{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Problems p = new Problems();
		boolean con = true;
		while(con){
			System.out.println("Problem 1: Grade Evaluation System \n Problem 2: Leap Year Check \n Problem 3: Day of the week \n Problem 4: Identify Default Values of Variables \n Case 5: exit");
			int c = sc.nextInt();
			switch(c){
				case 1:
					p.Grade();
					System.out.println();
					break;
				case 2:
					p.leapYear();	
					System.out.println();
					break;
				case 3:
					p.week();
					System.out.println();
					break;
				case 4:
					p.identify();
					System.out.println();
					break;
				default:
					con = false;
			}
		}
	}
}

class Problems{

	void Grade(){
		int math = 80;
		int science = 85;
		int history = 90;
		
		double avg = (math + science + history)/3;
		
		System.out.println("Average Marks: "+avg);
		if(avg>=90){
			System.out.println("Grade: A");
		}else if(70<=avg && avg<90){
			System.out.println("Grade: B");
		}else if(50<= avg && avg<70){
			System.out.println("Grade: C");
		}else if(30<= avg && avg<50){
			System.out.println("Grade: D");
		}else{
			System.out.println("Grade: Fail");
		}
	}

	void leapYear(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a year");
		int y = sc.nextInt();
		if((y%4 == 0 && y%100 != 0) ||  y%400 == 0){
			System.out.println(y+ " is a leap year");
		}else{
			System.out.println(y+ " is not a leap year");
		}
	}


	void week(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int w = sc.nextInt();
		
		switch(w){
			case 1:
				System.out.println("The day is Monday");
				break;
			case 2:
				System.out.println("The day is Tuesday");
				break;
			case 3:
				System.out.println("The day is Wednesday");
				break;
			case 4:
				System.out.println("The day is Thursday");
				break;
			case 5:
				System.out.println("The day is Friday");
				break;
			case 6:
				System.out.println("The day is Saturday");
				break;
			case 7:
				System.out.println("The day is Sunday");
				break;
			default:
				System.out.println("Invalid day number");
				break;
		}
	}


	void identify(){
		byte a=127;
		short b=32676;
		int c=123456;
		long d= 653221;
		float e = 345.9f;
		double f = 6543.7;
		char g = 'p';
		boolean h = true;
		
		System.out.println("byte : "+a);
		System.out.println("short : "+b);
		System.out.println("Int : "+c);
		System.out.println("long : "+d);
		System.out.println("float : "+e);
		System.out.println("double : "+f);
		System.out.println("char : "+g);
		System.out.println("boolean : "+h);
	}
}

