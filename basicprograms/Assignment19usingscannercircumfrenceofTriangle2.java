package basicprograms;

import java.util.Scanner;

public class Assignment19usingscannercircumfrenceofTriangle2

{
	 static int b;
	 static int h;
	 static int a;
	 static double area;
	 static double circumfrence;
	
	 
public static void main (String[] args)
{
Scanner Sc= new Scanner(System.in);
System.out.println("please enter the base, height and side of triangle");
int h  = Sc.nextInt();
int b = Sc.nextInt();
int a = Sc.nextInt();

//System.out.println("The base of the triangle " + b);
//System.out.println("please enter the height");
//int h = Sc.nextInt();
//System.out.println("The height of the triangle " + h);
//System.out.println("please enter the third side of triangle ");
//int a = Sc.nextInt();
//System.out.println("The side of the triangle " + a);
double area = 0.5*b*h;
System.out.println("The area of the triangle " + area);
double circumfrence =(a+b+h);
System.out.println("The circumfrence of the triangle " + circumfrence);
Sc.close();


	}
}

