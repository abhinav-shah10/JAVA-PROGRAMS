import java.util.Scanner;
public class sumdigits 
{
    int n,sum=0,i;
    void sod()
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENETR THE NUMBER \n");
        n= sc.nextInt();
        while(n>0)
        {
            sum+=n%10;
            n=n/10;
        }
    }
    void display()
    {
        System.out.println("the sum of digits is ="+sum);
    }
    public static void main(String args[])
    {
        sumdigits obj;
        obj= new sumdigits();
        obj.sod();
        obj.display();
    }
}
