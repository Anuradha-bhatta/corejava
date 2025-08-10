package basicprograms;

public class Assignment12usingmethodoverlaodingstaticandnonstaticmethods

{
	void add1() 
	{
		int a =10;
		int b =20;
		int sum=a+b;
		System.out.println(sum);

	}
	void add1(int x,int y) 
	{
	int z= x+ y;
	System.out.println(z);
	}
	void add1(int x,int y ,int z) 
	{
		int w= x+y+z;
		System.out.println(w);
	}
	 
public static void main (String[] args)
{
	
	Assignment12usingmethodoverlaodingstaticandnonstaticmethods obj=new Assignment12usingmethodoverlaodingstaticandnonstaticmethods();
	obj.add1();
	obj.add1(30,40);
	obj.add1(40,50,60);

	}
}

