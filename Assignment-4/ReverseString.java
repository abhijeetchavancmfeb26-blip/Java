import java.util.*;

class ReverseString{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String");
		String s = sc.nextLine();
		
		/*String ans="";
		for(int i=s.length()-1; i>=0; i--){
			ans = ans+s.charAt(i);
		}
		System.out.println("Reversed String: "+ans);*/

		StringBuilder sb = new StringBuilder(s);
		sb.reverse();
		String ans = sb.toString();
		System.out.println("Reversed String: "+ans);
	}
}