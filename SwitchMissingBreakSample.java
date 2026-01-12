public class SwitchMissingBreakSample {
    public static void run() {
        System.out.println("=== SwitchMissingBreakSample ===");
        int n = 1;
        switch (n) {
            case 1:
                System.out.print("A");
            case 2:
                System.out.print("B");
            default:
                System.out.println("C");
        }
    }
}