public class SwitchExprMissingDefaultSample {

    public static void run(){
        System.out.println("=== SwitchMissingBreakSample ===");
        int n = 1;
        switch (n) {
            case 1:
                System.out.println("A");
            case 2:
                System.out.println("B");
            default:
                System.out.println("C");
        }
    }
}