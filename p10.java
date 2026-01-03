public class p10 {
    public static void main(String[] args) {
        char c='A';
        Switch(c){
            default:
                System.out.println("Z");
                break;
                case 65://duplicate label error will be occur
                System.out.println("Y");
                break;
                case 'A':
                System.out.println("X");
                break;
        }
    }
}
