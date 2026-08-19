class  not
{
 public static void main(String arg[])
 {

  
  for(int i=1;i<=6;i++)
  {       int s=0;
		  int b=i;
			for(int f=1;f<b;f++)
			{	
			if(b%f==0)
			{
			s=s+f;
			}
		  }
		  
			  if(s==b)
			  {
			   System.out.println(b+"perfect");
			  }
			  else
			  {
				 System.out.println(b+" not perfect");  
			  }
  }
 }
}