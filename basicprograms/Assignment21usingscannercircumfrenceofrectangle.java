package basicprograms;

import java.util.Scanner;

public class Assignment21usingscannercircumfrenceofrectangle

{
	 static int length;
	 static int breadth;
	 static double area;
	 static double circumfrence;
	
	 
public static void main (String[] args)
{
Scanner Sc= new Scanner(System.in);
System.out.println("please enter the length and breadth of a rectangle");
int length   = Sc.nextInt();
int breadth   = Sc.nextInt();
double area = length*breadth;
System.out.println("The area of the square " + area);
double circumfrence =2*(length +breadth);
System.out.println("The circumfrence of the square " + circumfrence);
Sc.close();


	}
}

