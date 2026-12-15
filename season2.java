import java.util.Scanner;
public class season2 
{
    int m;
    String s;
    void month()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the month number\n");
        m= sc.nextInt();
        if(m==1||m==12||m==2)
            s="WINTER";
        else if(m==3||m==4||m==5)
            s="SPRING";
        else if(m==6||m==7||m==8)
            s="SUMMER";
        else if(m==9||m==10||m==11)
            s="AUTUMN";
        else
            s="bogus month";
    }
    void display()
    {
        System.out.println("the month number="+m+"correspond to month="+s);
    }
    public static void main(String args[])
    {
        season2 ob= new season2();
        ob.month();
        ob.display();
    }
}
