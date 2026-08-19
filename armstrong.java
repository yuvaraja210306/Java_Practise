class  armstrong
{
  public static void main(String arg[])
 {
  int sum=0;
  int c=153;
  int d=c;
  while(c!=0)
  {
    int rem=c%10;
	sum=sum+rem*rem*rem;
	c=c/10;
  }
  if(d==sum)
  {
    System.out.println(d+"this is armstrong number");
  }
  else
  {
	System.out.println(d+"this is not armstrong number");  
  }	  
 } 
}