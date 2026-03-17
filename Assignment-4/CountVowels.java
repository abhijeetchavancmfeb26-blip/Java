import java.util.*;

class CountVowels{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		int v=0;
		char[] ch = s.toCharArray();
		for(char c:ch){
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c=='u'){
				v++;	
			}
		}
		System.out.println("The number of vowels in " +s+ " is " +v );
	}
}