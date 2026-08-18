class palindro
{
   public static void main(String arg[])
   {
    int sum=0;
	int a=345;
	while(a==0)
	{
	int rem=a%10;
	 sum=sum*10+rem;
	 a=a/10;
	}
	{
	  System.out.println("palindrome"+sum);
	}
   }
}