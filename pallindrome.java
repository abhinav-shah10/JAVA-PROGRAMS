import java.util.Scanner;
public class pallindrome 
{
    int n,num,sum=0,i,rem;
    void rev()
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("ENteR THE NUMBER \n");
        n= sc.nextInt();
        num=n;                                       //to store the original number
        while(n>0)
        {
            rem=n%10;
            sum= sum*10+rem;
            n=n/10;
        }
    }
    void display()
    {
        if(sum==num)
        {
            System.out.println("the number is pallindrome\n");
        }
        else
        {
            System.out.println("the number is not palllindrome\n");
        }
    }
    public static void main(String args[])
    {
        pallindrome obj;
        obj= new pallindrome();
        obj.rev();
        obj.display();
    }
}
