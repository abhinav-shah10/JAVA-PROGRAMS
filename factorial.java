import java.util.Scanner;
public class factorial 
{
    int n,f=1,i;
    void fact()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enetr the number of which factorial is to be found \n");
        n=sc.nextInt();
        for (i=1;i<=n;i++)
        {
            f=f*i;
        }
        System.out.println("the factorial of the number is "+f); 
    }    
    public static void main(String args[])
    {
        factorial obj = new factorial();
        obj.fact();

    }
}
