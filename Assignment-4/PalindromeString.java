import java.util.*;

class PalindromeString{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String");
		String s = sc.next();
		
		if(checkPalindrome(s)){
			System.out.println("The String "+s+" is a palindrome");
		}else{
			System.out.println("The String "+s+" is not a palindrome");

		}
	}
	
	public static boolean checkPalindrome(String s){
		int l = 0 , r=s.length()-1;
		while(l<r){
			if(s.charAt(l) != s.charAt(r)){
				return false;
			}
			l++;
			r--;
		}
		return true;

	} 
}