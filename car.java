public class car{
	public static void main(String[] args){
		int km=19999;
		if(km>20000){
			System.out.print("car need full service:");
		}
		else{
			if(km>=10000 && km<=20000){
				System.out.print("car need semi service:");
			}
			else{
				System.out.print("car need general service:");
			}
		}
}
}
				