import java.util.Scanner;
public class array2 
{
    int n,i,max=0;
    void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements");
        n= sc.nextInt();
        int A[];
        A= new int[n];
        for (i=0;i<n;i++)
        {
            System.out.println("enter the element"+i);
            A[i]= sc.nextInt();
            if(A[i]>max)
            {
                max=A[i];
            }
        }
    }
        void display()
        {
            System.out.println("the largest elemnet from the array= "+max);
        }
        public static void main(String args[])
            {
                array2 obj = new array2();
                obj.input();
                obj.display();
            }
}
