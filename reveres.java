class  revers
{
   public static void main(String arg[])
  {
    int sum=0;
	int b=147;
	while(b!=0)
	{
	 int rem=b%10;
	 sum=sum*10+rem;
	 b=b/10;
	}
	{
	  System.out.println(sum);
	}
  } 
}