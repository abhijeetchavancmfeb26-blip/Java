class StringConcat{
	public static void main(String[] args){
		String str1 = "hello";
		String str2 = "world";
		String str3 = str1 + str2;

		boolean c = str3.equals(str1);
		System.out.println("Is str3 pointing to the same object as str1? "+c);
	}
}