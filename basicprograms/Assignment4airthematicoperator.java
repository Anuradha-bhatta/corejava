package basicprograms;

public class Assignment4airthematicoperator

{
	static int a = 10; 					//static variable
	 int b ;							//non static variable

	static void add()					//static method				
	{
		Assignment4airthematicoperator A1= new Assignment4airthematicoperator();   			//creating obj of class to access non static variable inside a static method
		A1.b =30;
		int c = (a+A1.b);				//using ref variable to access non static b 
		
		System.out.println(c);	
	}
	static void diff()
	{
		Assignment4airthematicoperator A1= new Assignment4airthematicoperator();
		A1.b =50;
		int d = (A1.b-a);
		System.out.println(d);
	}
	
	static void mul()
	{
		Assignment4airthematicoperator A1= new Assignment4airthematicoperator();
		A1.b =60;
		int e = (a*A1.b);
		System.out.println(e);
				;
	}
	static void div()
	{
		Assignment4airthematicoperator A1= new Assignment4airthematicoperator();
		A1.b =80;
		int f = (A1.b/a);
		System.out.println(f);
	}
	static void mod()
	{
		Assignment4airthematicoperator A1= new Assignment4airthematicoperator();
		A1.b =100;
	 int g = (A1.b%a);
	 System.out.println(g);
	}
public static void main (String[] args)
{
	add();
	diff();
	mul();
	div();
	mod();
	
	}

	}

