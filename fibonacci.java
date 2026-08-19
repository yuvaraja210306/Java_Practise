class fibo
{
  public static void main(String arg[])
  {
   int a=6;
   int b=15;
   for(int i=0;i<=20;i++)
   {
     int c=a+b;
	 System.out.println(c);
	 a=b;
	 b=c;
   }
  }
}