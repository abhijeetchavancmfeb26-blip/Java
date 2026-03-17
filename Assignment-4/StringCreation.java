class StringCreation{
	public static void main(String[] args){
		String str1 = new String("hello");
		String str2 = new String("hello");
		
		boolean c = (str1 == str2);
		boolean c1 = str1.equals(str2);
		
		System.out.println("Using == : " +(str1 == str2));
		
		System.out.println("Using .equals() : " +c1);
		
	}
}