import java.util.*;
class swap 
{
    int a,b;
    void swapping()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of A and B \n");
        a=sc.nextInt();
        b=sc.nextInt();
        int t;
        t=a;
        a=b;
        b=t;
    }
    void display()
    {
        System.out.println("A= "+a);
        System.out.println("B= "+b);
    }
    public static void main(String args[])
    {
        swap obj;
        obj=new swap();
        obj.swapping();
        obj.display();
    }
}
