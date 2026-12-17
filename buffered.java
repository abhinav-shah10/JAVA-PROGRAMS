import java.io.*;
public class buffered
{
    String name;
    void display()throws IOException
    {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(is);
        System.out.println("enter your name ");
        name = br.readLine();
        System.out.println("name=\t"+name);
    }
    public static void main(String args[]) throws IOException
    {
        buffered obj = new buffered();
        obj.display();
    }
}
