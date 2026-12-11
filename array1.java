import java.util.Scanner;
public class array1 
{
    int n,i,sum=0;
    void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENETR THE NUMBER OF ELEMENTS IN AN ARRAY");
        n= sc.nextInt();
        int A[];
        A= new int[n];
        for(i=0;i<n;i++)
        {
            System.out.println("enter the element"+i);
            A[i]=sc.nextInt();
            sum=sum+A[i];
        }
    }
    void display()
    {
        System.out.println("SUM OF ARRRAY ELEMENTS = "+sum);
    }
    public static void main(String args[])
    {
        array1 obj = new array1();
        obj.input();
        obj.display();
    }
}
