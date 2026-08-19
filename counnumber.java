import java.util.*;
class counnumber
{
  public static void main(String arg[])
 {
   System.out.println("enter a number");
   Scanner dg=new Scanner(System.in);
   int g=dg.nextInt();
   int c=0;
   for(g=1;g<=45;g++)
   {   
   if(g%2==0)
   {
   System.out.println(c);	   
   }
   c++;
   }
   
   
 } 
}