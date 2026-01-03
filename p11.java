// Nested switch case
class P11
{
public static void main(String args[])
{  
 int a=1,b=2;
switch(a)
{
case 1:
       switch(b)
        {
          case 2:
	  System.out.println("X");
           break;
          default:
	  System.out.println("Nil 1");
          break;
       }
break;
default:
System.out.println("Nil 2");
break;
}

}
} 

