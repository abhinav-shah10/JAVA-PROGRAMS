import java.util.Scanner;
public class day16 
    {
       int i,n,num;
        int sum=0,esum=0,osum=0;
        int ectr=0,octr=0; 
        void evenodd()
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the number of terms");
            n= sc.nextInt();
            for(i=0;i<n;i++)
            {
                System.out.println("ENTER THE NUMBER"+i+1);
                num=sc.nextInt();
                if(num%2==0)
                {
                    ectr++;
                    esum+=num;
                }
                else
                {
                    octr++;
                    osum+=num;
                }
                sum+=num;
            }
        }
        void display()
        {
            System.out.println("the number of even numbers= "+ectr);
            System.out.println("the number of odd numbers= "+octr);
            System.out.println("the sum of even numbers= "+esum);
            System.out.println("the sum of odd numbers= "+osum);
            System.out.println("the total sum of numbers= "+sum);

        }
        public static void main(String args[])
        {
            day16 obj;
            obj=new day16();
            obj.evenodd();
            obj.display();
        }
    }
