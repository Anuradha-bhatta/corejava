package basicprograms;

import java.util.Scanner;

public class Assignment20usingscannercircumfrenceofsquare

{
	 static int side;
	 static double area;
	 static double circumfrence;
	
	 
public static void main (String[] args)
{
Scanner Sc= new Scanner(System.in);
System.out.println("please enter the side of a square");
int side   = Sc.nextInt();
double area = side*side;
System.out.println("The area of the square " + area);
double circumfrence =(4*side);
System.out.println("The circumfrence of the square " + circumfrence);
Sc.close();


	}
}

