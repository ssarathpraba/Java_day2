import java.util.Scanner;
public class p7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        char c=sc.next().charAt(0);
        if(((int)c>=65) && ((int)c<=90)){
            System.out.println("Capital");
        }else if(((int)c>=97) && ((int)c<=122)){
            System.out.println("Small");
        }else if(((int)c>=48) && ((int)c<=57)){
            System.out.println("Numeric");
        }else if((((int)c>=33) && ((int)c<=47))||(((int)c>=58) && ((int)c<=64))||(((int)c>=91) && ((int)c<=96))||(((int)c>=123) && ((int)c<=126))){
            System.out.println("Symbols");
        }else{
            System.out.println("Extended Ascii");
        }
    }
}
