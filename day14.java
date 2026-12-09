import java.util.Scanner;
class day14 
{
    int add()
    {
        Scanner sc= new Scanner(System.in);
        int n,num;
        int sum=0;
        System.out.println("enter the number of terns\n");
        n= sc.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.println("enetr the number "+i);
            num=sc.nextInt();
            sum= sum+num;
        }
        return sum;
    }
    public static void main(String args[])
    {
        int s;
        day14 obj;
        obj= new day14();
        s=obj.add();
        System.out.println("the sum of entered numbers is "+s);
    }
}
