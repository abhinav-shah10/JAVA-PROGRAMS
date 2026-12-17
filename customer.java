import java.util.Scanner;
public class customer 
{
    String name ,cell,pkg;
    int age;
    void accept()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the customer name\n");
        name = sc.nextLine();
        System.out.println("enter the customer cell\n");
        cell = sc.nextLine();
        System.out.println("enter the customer package\n");
        pkg = sc.nextLine();
        System.out.println("enter the customer age\n");
        age = sc.nextInt();
    }
    void display()
    {
        System.out.println("customer name :"+name);
        System.out.println("customer cell no  :"+cell);
        System.out.println("customer package :"+pkg);
         System.out.println("customer age:"+age);
    }
}
class customerout
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter the number of customers:");
        n= sc.nextInt();
        customer obj[] = new customer[3];
        for (int i=0;i<n;i++)
        {
            obj[i]=new customer();
            System.out.println("enter thr details of customer "+(i+1));
            obj[i].accept();
        }
        System.out.println("*****CUSTOMER DETAILS******");
        for(int i=0;i<n;i++)
        {
            System.out.println("\nCUSTOMER"+(i+1));
            obj[i].display();
        }
    }
}
