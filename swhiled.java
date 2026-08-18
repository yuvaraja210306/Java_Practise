import java.util.*;
class  whilek
{
  public static void main(String arg[])
  {
    int sum=0;
   for(int i=100;i<=200;i++)
   {
    if(i%9==0)
	{
	sum=sum+i;
	
	  System.out.println(i);
	}
   }
   System.out.println(sum);
  }
}