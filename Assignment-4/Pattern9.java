class Pattern9{
	public static void main(String[] args){

		for(int i=1; i<=5;i++){
			for(int k =5-i ; k>=0; k-- ){
				System.out.print(" ");
			}

			for(int j=1;j<=i;j++){
				System.out.print("*");
			}
			for(int l=1; l<i; l++){
				System.out.print("*");
			}
			System.out.println();
		}

		for(int i=1; i<=4;i++){
			for(int k =0 ; k<=i; k++ ){
				System.out.print(" ");
			}
			for(int j=i;j<=4;j++){
				System.out.print("*");
			}
			for(int l=i; l<4; l++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}