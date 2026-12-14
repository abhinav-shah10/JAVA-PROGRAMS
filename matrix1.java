import java.util.Scanner;
public class matrix1 
{
    int A[][];
    int r,c;
    void create()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows and columns");
        r= sc.nextInt();
        c= sc.nextInt();
        A= new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.println("enter the value for row "+i+"and column "+j);
                A[i][j]= sc.nextInt();
            }
        }
    }
    void display()
    {
        for(int i=0;i<r;i++)
        {
            for (int j=0;j<c;j++)
            {
                System.out.print(A[i][j]+"\t");
            }
            System.out.println("\n");
        }
    }
    public static void main(String args[])
    {
        matrix1 obj= new matrix1();
        obj.create();
        obj.display();
    }
}
