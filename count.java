import java.util.*;
class  counted
{
  public static void main(String arg[])
 {
  int count=0;
  for(int i=1;i<=100;i++)
  {
	if(i%2==0)
	{	
    count++;
	System.out.println(count);
	}
	
  }
  System.out.println(count);
 } 
}