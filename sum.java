import java.util.Scanner;
class  sum
{
  public static void main(String arg[])
 {
   System.out.println("sum");
   Scanner obj=new Scanner(System.in);
   int n=obj.nextInt();
   int sum=0;
   while(n!=7 && n!=5)
   {
     int rem=n%10;
	 sum=sum*10+rem;
	 n=n/10;
   }
   System.out.println("sum of reverese"+sum);
 } 
  
}