
import java.util.*;

public class toy
{
    String tid, name;
    int qty;
    double price, tp;

    void calculate()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the TID:");
        tid = sc.nextLine();
        System.out.println("Enter the name:");
        name = sc.nextLine();
        System.out.println("Enter the price:");
        price = sc.nextDouble();
        System.out.println("Enter the quantity:");
        qty = sc.nextInt();
        tp = price * qty;
    }

    void display()
    {
        System.out.println("NAME:\t" + name);
        System.out.println("TOY ID:\t" + tid);
        System.out.println("Price:\t" + price);
        System.out.println("Quantity:\t" + qty);
        System.out.println("Total Price:\t" + tp);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of toys:");
        int n = sc.nextInt();
        toy t[] = new toy[n];
        for(int i=0; i<n; i++)
        {
            t[i] = new toy();
            System.out.println("\nEnter details of toy " + (i+1));
            t[i].calculate();
        }
        System.out.println("\nTOY DETAILS");
        for(int i=0; i<n; i++)
        {
            t[i].display();
        }
    }
}
