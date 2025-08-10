package basicprograms;

 class Sub // had to remove public keyword here as this file had multiple public classes 
{
	public static void diff()
	{
	int d =30;
	int e= 40;
	int f= e-d;
	System.out.println(f);
	
	}
}

public class Addition

{
	
	  public static void add()
	  {
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println(c);	
	  }
	
public static void main (String[] args)
 
{
	int a = 10;
	int b = 20;
	add();
	Sub.diff();
	if (a>b)
	{
		System.out.println(a);
	}
			else if (b>a)
			{
				System.out.println(b);
			}
			else 
			{
				System.out.println("none");
			}
			}

}



