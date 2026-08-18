import java.util.*;
class  factori
{
   public static void main(String arg[])
   {
	 System.out.println("enter factori");
     Scanner mmm=new Scanner(System.in);
     int d=mmm.nextInt();	 
     int sum=1;
	 while(d!=0)
	 {
	  int rem=d%10;
	  sum=sum*d;
	  d=d/10;
	 }
	 System.out.println(sum);
	 
   }
}