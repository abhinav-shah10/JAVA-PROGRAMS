import java.util.*;
public class day17 
{
    double sal,bon,tax,fsal;
    void calculate()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your salary");
        sal = sc.nextDouble();
        bon = sal*10/100;
        double total = sal+bon;
        tax = total*5/100;
        fsal = total-tax;
    }
    void display()
    {
        System.out.println("THE SALARY IS = "+sal);
        System.out.println("THE bonus IS = "+bon);
        System.out.println("THE tax IS = "+tax);
        System.out.println("THE final salary IS = "+fsal);
    }
    public static void main(String args[])
    {
        day17 obj;
        obj= new day17();
        obj.calculate();
        obj.display();
    }

}
