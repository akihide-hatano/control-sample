public class SwitchStmtSample {
    public static void run(){
        System.out.println("=== SwitchStmtSample ===");
        int n = 2;
        switch (n) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");
                break;
            case 3:
                System.out.println("three");
                break;
            default:
                break;
        }
    }
}