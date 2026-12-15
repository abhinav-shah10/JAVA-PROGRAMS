import java.util.Scanner;
public class weekday 
{
    int w;
    String d;
    void dayname()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the day number of the week\n");
        w= sc.nextInt();
        switch(w)
        {
            case 1:
                d="MONDAY";
                break;
            case 2:
                d="TUESDAY";
                break;
            case 3:
                d="WEDNESDAY";
                break;
            case 4:
                d="THURSDAY";
                break;
            case 5:
                d="FRIDAY";
                break;
            case 6:
                d="SATURDAY";
                break;
            case 7:
                d="SUNDAY";
                break;
            default:
                d="invalid day number ";
        }
    }
    void display()
    {
        System.out.println("the week day name =\t"+d);
    }
    public static void main(String args[])
    {
        weekday ob = new weekday();
        ob.dayname();
        ob.display();
    }
}
