import java.util.Scanner;
public class largest 
{
    int a,b,c;
    void large()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter three numbers\n");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>b&&a>c)
        {
            System.out.println("largest number is= "+a);
        }
        else if(b>a&&b>c)
        {
            System.out.println("largest number is= "+b);
        }
        else
        {
            System.out.println("largest number is= "+c);
        }
    }    
    public static void main(String args[])
    {
        largest obj;
        obj=new largest();
        obj.large();
    }
}
