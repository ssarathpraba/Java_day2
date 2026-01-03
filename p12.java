public class p12 {
    public static void main(String[] args) {
        int x=1;
        switch (x++) {
            case 1:
                System.out.println("X is "+x);
                break;
            default:
                System.out.println("Y");
                break;
            case 2:
                System.out.println("Z");
                break;
        }
    }
}
