class find{
	public static void main(String[] args){
		int a=35;
		int b=34;
		int c=11;
		int greatest;
		if(a>=b && a>=c){
			greatest = a;
		}
		else if(b>=a && b>=c){
			greatest = b;
		}
		else {
			greatest = c;
		}
			System.out.println("greatest is:"+greatest);
}
}
