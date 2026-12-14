import java.util.*;
class student
{
	Scanner obj=new Scanner(System.in);

	int x;
	int y;

	int tot;
	void sum()
	{
		System.out.println("Pls Enter 1st Numbmer");
		x=obj.nextInt();
		System.out.println("Pls Enter 2nd Numbmer");
		y=obj.nextInt();

		tot=x+y;

		System.out.println("The Grand Total is "+tot);
	}
	public static void main(String args[])
	{
		student obj;
		obj=new student();
		obj.sum();
	}
}