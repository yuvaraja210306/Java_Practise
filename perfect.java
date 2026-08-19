class  prefect
{
 public static void main(String arg[])
 {
  int s=0;
  int n=6;
  for(int i=1;i<n;i++)
  {
    if(n%i==0)
	{
	s=s+i;
	}
  }
  if(s==n)
  {
   System.out.println("perfect");
  }
  else
  {
	 System.out.println(" not perfect");  
  }
 }
}