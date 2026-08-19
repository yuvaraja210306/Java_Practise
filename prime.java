class prime
{
   public static void main(String arg[])
   {
   
	for(int j=1;j<=100;j++){
		int c=0;
		int  a=j;
			for(int i=2;i<a;i++)
			{ 
		
				 if(a%i==0) 
				 {
				 c++;	
				 }	
			}	 
			 if(c==0)
			 {
			  System.out.println(j+"this prime no"); 
			 }
			 else
			 {
			   System.out.println(j+"this is not a prime no");
			 }
	
	}
    
	
	
   }
}