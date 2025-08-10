package basicprograms;

import java.util.function.DoubleFunction;

public class Assignment11usingmathclass

{
	static int a = 40;
	static int b = 30;
	
public static void main (String[] args)
{
	int z = Math.min(a, b);
	System.out.println(z);
	int x = Math.max(a,b);
	System.out.println(x);
	int y = Math.addExact(a, b);
	System.out.println(y);
	int d= Math.subtractExact(a, b);
	System.out.println(d);
	double e = Math.sqrt(a);
	System.out.println(e);
	double f = Math.random();
	System.out.println(f);
	}

	}

