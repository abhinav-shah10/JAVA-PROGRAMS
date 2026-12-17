import java.util.Scanner;
public class array3 
{
    int X[][];
    int r,c,i,j,s;
    void create()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows and columns \n");
        r= sc.nextInt();
        c= sc.nextInt();
        X= new int[r][c];
        for(i=0;i<r;i++)
        {
            for(j=0;j<c;j++)
            {
                System.out.println("enter the value for row "+i+"and column "+j);
                X[i][j]=sc.nextInt();
            }
        }
    }
    void calculate()
    {
        for(i=0;i<r;i++)
        {
            s=0;
            for(j=0;j<c;j++)
            {
                s=s+X[i][j];
            }
            System.out.println("the of row "+0+"=\t"+s);
        }
    }
    public static void main(String args[])
    {
        array3 obj= new array3();
        obj.create();
        obj.calculate();
    }
}
