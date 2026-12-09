import java.util.*;
public class day15 
{
    String name,add,stream,branch,gender;
    int roll_no,age;
    void input()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your name\n");
        name= sc.nextLine();
        System.out.println("enter your address\n");
        add= sc.nextLine();
        System.out.println("enter your gender\n");
        gender= sc.nextLine();
        System.out.println("enter your stream\n");
        stream= sc.nextLine();
        System.out.println("enter your branch\n");
        branch= sc.nextLine();
        System.out.println("enter your roll number\n");
        roll_no= sc.nextInt();
        System.out.println("enter your age\n");
        age= sc.nextInt();
    }  
    void display()
    {
        System.out.println("personal details are\n ");
        System.out.println("NAME "+name);
        System.out.println("age "+age);
        System.out.println("gender "+gender);
        System.out.println("roll number "+roll_no);
        System.out.println("stream "+stream);
        System.out.println("branch "+branch);
        System.out.println("address "+add);
    }
    public static void main(String args[])
    {
        day15 obj;
        obj=new day15();
        obj.input();
        obj.display();
    }
}
