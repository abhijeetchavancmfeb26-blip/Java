
class GradeEvaluation{
	public static void main(String[] args){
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
}