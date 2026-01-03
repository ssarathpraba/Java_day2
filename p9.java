import java.util.Scanner;
class P9
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
String s;
System.out.print("Enter a month : ");
s=sc.next();
switch(s)
{
default:
System.out.println("please enter the valid input");
break;
case "jan":
case "feb":
case "mar":
System.out.println("Winter is coming");
break;
case "apr":
case "may":
case "jun":
System.out.println("Summer");
break;
case "jul":
case "aug":
case "sep":
System.out.println("Spring");
break;
case "oct":
case "nov":
case "dec":
System.out.println("Autumn" );
break;
}
}
} 


