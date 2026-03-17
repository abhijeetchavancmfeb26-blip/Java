class Pattern2{
	public static void main(String[] args){

		for(int i=1; i<=5;i++){
			boolean c=true;
			for(int j=1;j<=i;j++){
				if(c){
					System.out.print(j);
					c=false;
					continue;
				}
				System.out.print("*"+j);
			}
			System.out.println();
		}
	}
}