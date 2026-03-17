class StringLiteral{
	public static void main(String[] args){
		String str1 = "hello";
		String str2 = "hello";
		
		boolean c = (str1 == str2);
		
		if(str1==str2){
			System.out.println("Both variables point to the same object: " +(str1 == str2) );
		}else{
			System.out.println("Both variables point to the same object: "+c );

		}
	}
}