import java.util.Scanner;
public class day13 
{
    public static void main(String args[])
    {
        int x,y,sum;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the value of x and y:");
        x= obj.nextInt();
        y= obj.nextInt();
        sum=x+y;
        System.out.println("the sum of x and y is "+sum);
    }
}
