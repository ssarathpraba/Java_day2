import java.util.Scanner;

public class p6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        if(n<10){
            System.out.print("Single digit");
        }else if(n<100){
            System.out.print("double digit");
        }else if(n<1000){
            System.out.print("three digit");
        }else if(n<10000){
            System.out.print("Four digit");
        }else{
            System.out.print("Out of range");
        }
    }
}
