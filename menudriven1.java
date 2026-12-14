import java.util.*;
public class menudriven1 
{
    int a,b;
    Scanner sc= new Scanner(System.in);
    void add()
    {
        System.out.println("enetr the two numbers:");
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("the sum is =\t"+(a+b));
    }
    void sub()
    {
        System.out.println("enetr the two numbers:");
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("the difference is=\t"+(a-b));
    }
    void mul()
    {
        System.out.println("enetr the two numbers:");
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("the product is =\t"+(a*b));
    }
    void div()
    {
        System.out.println("enetr the two numbers:");
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("the quotient is=\t"+(a/b));
    }
    void mod()
    {
        System.out.println("enetr the two numbers:");
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("THE REMAINDER IS =\t"+(a%b));
    }
    void menu()
    {
        System.out.println("****MENU DRIVEN PROGRAM*****\n");
        System.out.println("eetr 1 for add\n");
        System.out.println("enter 2 for subtarction\n");
        System.out.println("enetr 3 for multiplication\n");
        System.out.println("enter 4 for divison\n");
        System.out.println("enetr 5 for modulous\n");
        System.out.println("enter 6 to exit menu\n");
    }
    public static void main(String args[])
    {
        int x=1,ch;
        Scanner sc= new Scanner(System.in);
        menudriven1 obj = new menudriven1();
        while(x==1)
        {
            obj.menu();
            System.out.println("enter your choice:");
            ch= sc.nextInt();
            switch(ch)
            {
                case 1:
                    obj.add();
                    break;
                case 2:
                    obj.sub();
                    break;
                case 3:
                    obj.mul();
                    break;
                case 4:
                    obj.div();
                    break;
                case 5:
                    obj.mod();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("invalid choice");
            }
            System.out.println("do you want to continue 1 or 2\n");
            x= sc.nextInt();
        }
    }
}
