public class p5 {
    public static void main(String[] args) {
        byte a=64;
        byte b;
        int i;
        System.out.println("2 4 8 16 32 64 128 256 512 1024");
        System.out.println("Original value of A:"+a);
        i=(a>>2);//left side
        System.out.println("I=a>>2:\t"+i);
        b=(byte)(i<<2);//right side
        System.out.println("B=I<<2:\t"+b);
        i=(a<<2);
        System.out.println("I=a<<2:\t"+i);
    }
}
