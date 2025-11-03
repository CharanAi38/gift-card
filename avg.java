class Sneha{
	public static void main(String[] args){
		int s1=90;
		int s2=90;
		int s3=90;
		int s4=49;
		int s5=37;
                int total_marks=(s1+s2+s3+s4+s5);
                if (s1<=35||s2<=35||s3<=35||s4<=35||s5<=35){
                   System.out.println("fail");
                }else{
                     double avg=total_marks/5.0;
		 
                  
	                if(avg>=90){
		                System.out.print("she get outstanding rank:");
		            }
		            else{
		              if(avg>=75){
			              System.out.print("she get distintion rank:");
		              }else{
                        if (avg>=65){
			                System.out.print("she get first  class:");

                        
                        }else{
                            System.out.print("pass");
 		                }
		           
		            

                    }
		            }
		            	
		            }
}
}



