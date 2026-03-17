class Pattern1{
	public static void main(String[] args){
		int count=1;
		for(int i=1; i<=5;i++){
			boolean c=true;
			for(int j=1;j<=i;j++){
				if(c){
					System.out.print(count);
					c=false;
					continue;
				}
				System.out.print("*"+count);
			}
			System.out.println();
			count++;
		}
		count--;
		for(int i=1; i<=5;i++){
			boolean c=true;
			for(int j=i;j<=5;j++){
				if(c){
					System.out.print(count);
					c=false;
					continue;
				}
				System.out.print("*"+count);
			}
			System.out.println();
			count--;
		}
	}
}