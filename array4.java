import java.util.Scanner;
public class array4 
{
    int x[][];
    int i,j,r,c,max;
    void matrix()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows and columns \n");
        r= sc.nextInt();
        c= sc.nextInt();
        x= new int[r][c];
        for(i=0;i<r;i++)
        {
            for(j=0;j<c;j++)
            {
                System.out.println("Enter the value of row"+i+"and column "+j);
                x[i][j]= sc.nextInt();
            }
        }
        max=x[0][0];
    }
    void calculate()
    {
        for(i=0;i<r;i++)
        {
            for(j=0;j<c;j++)
            {
                if(x[i][j]>max)
                    max=x[i][j];
            }
        }
    }
    void display()
    {
        System.out.println("MAXIMUM ELEMENT FROM MATRIX"+max);
    }
    public static void main(String args[])
    {
        array4 obj = new array4();
        obj.matrix();
        obj.calculate();
        obj.display();
    }
}
