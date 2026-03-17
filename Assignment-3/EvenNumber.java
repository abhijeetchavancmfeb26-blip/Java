class EvenNumber{
	public static void main(String[] args){
		new EvenNumber().printEvenNumber();
	}
	public void printEvenNumber(){
		int n=2;
		while(n<=50){
			System.out.print(n + " ");
			n += 2;
		}
	}
}