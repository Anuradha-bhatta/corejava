package basicprograms;

import java.util.Scanner;

public class Assignment8usingnestedifblock

{
	 static int age;
	 static String gender;
	
public static void main (String[] args)
{
Scanner Sc= new Scanner(System.in);
System.out.println("please enter the age");
int age = Sc.nextInt();

System.out.println("please enter the gender");
String gender = Sc.next();

System.out.println("The age of the person " + age);
System.out.println("The geneder of the person " + gender);
Sc.close();

if (age<=20 && gender== "male")
{
	System.out.println (" The person is eligible for TES");
	
}
else if(age<=20 && gender == "female")
{
	System.out.println (" Females are not eligible for TES");
	}
else if(age>=25)
{
	System.out.println (" your age is over for TES");
}

else 
{
	System.out.println (" Appear for SSB next year");	
}
	}
}

