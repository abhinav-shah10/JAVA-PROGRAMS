import java.util.Scanner;
public class season 
{
    public static void main(String args[])
    {
        int m;
        String s;
        Scanner sc = new Scanner(System.in);
        m= sc.nextInt();
        switch(m)
        {
            case 12:
            case 1:
            case 2:
                s="WINTER";
                break;
            case 3:
            case 4:
            case 5:
                s="SPRING";
                break;
            case 6:
            case 7:
            case 8:
                s="SUMMER";
                break;
            case 9:
            case 10:
            case 11:
                s="AUTUMN";
                break;
            default:
                s="INVALID MONTH- PLEASE ENTER VALUE FROM 1 TO 12";
        }
        System.out.println("your season is =\t"+s);
    }
}

