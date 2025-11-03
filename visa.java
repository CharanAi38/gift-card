class visa{
	public static void main(String[] args){
		int age=21; 
		Boolean passport=true;
		if(age>=18 && passport){

			System.out.print("visa application is accepted:");
		}
		else{
			if(age>=18 && !passport){

			System.out.print("visa application is rejected:");
		
		}
		else{
			System.out.print("visa not allowed:");
		}
}
}
}


	