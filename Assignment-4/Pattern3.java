class Pattern3{
	public static void main(String[] args){

		for(int i=0; i<=4;i++){
			boolean c=true;
			for(int j=0;j<=i;j++){
				if(c){
					System.out.print((1+(j*2)));
					c=false;
					continue;
				}

				System.out.print("*"+(1+(j*2)));
			}
			System.out.println();
		}
	}
}