public class p3 {
    public static void main(String[] args) {
        int a=10;
        int b=5;
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("Before Swapping A:10 B:5\nAfter Swapping A:"+a+" B:"+b);
    }
}
