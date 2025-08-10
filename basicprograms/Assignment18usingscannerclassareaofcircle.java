package basicprograms;

import java.util.Scanner;

public class Assignment18usingscannerclassareaofcircle

{
	 static int radius;
	 static double area;
	 final static double pi= 3.14;
	 
public static void main (String[] args)
{
Scanner Sc= new Scanner(System.in);
System.out.println("please enter the radius");
int radius = Sc.nextInt();
System.out.println("The radius of the circle " + radius);
double area = pi*radius*radius;
System.out.println("The area of the circle " + area);

Sc.close();


	}
}

