import java.util.Scanner;
public class grade 
{
    int m;
    String g;
    void grading()
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the mark student has obtained \n");
        m= sc.nextInt();
        if(m>=90&&m<100)
            g="O";
        else if(m>=80&&m<90)
            g="E";
        else if(m>=70&&m<80)
            g="A";
        else if(m>=60&&m<70)
            g="B";
        else if(m>=50&&m<60)
            g="C";
        else if(m>=40&&m<50)
            g="D";
        else if(m<40&&m>=0)
            g="F";
        else
            g="INVALID MARKS";
    }
    void display()
    {
        System.out.println("THE MARKS OBTAINED IS ="+m+" and its correspondace grade is="+g);
    }
    public static void main(String args[])
    {
        grade obj = new grade();
        obj.grading();
        obj.display();
    }

}
