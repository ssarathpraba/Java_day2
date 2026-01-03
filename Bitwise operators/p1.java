public class p1 {
    public static void main(String[] args){
        int a=60;
        int b=13;
        int c=a&b;//and
        System.out.println("A-60&B-13:"+c);
        int d=a|b;//OR
        System.out.println("A-60|B-13:"+d);
        int e=a^b;
        System.out.println("A-60^B-13:"+e);
        int f=~a;
        System.out.print("~A-60:"+f);
    }
}
