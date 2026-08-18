class  armstrong
{
  public static void main(String arg[])
 {
  int sum=0;
  int c=587;
  while(c!=0)
  {
    int rem=c%10;
	sum=sum+rem*rem*rem;
	c=c/10;
  }
  {
    System.out.println(sum);
  }
 } 
}