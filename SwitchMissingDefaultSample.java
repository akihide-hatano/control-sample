public class SwitchMissingDefaultSample {

    public static void run(){
        System.out.println("=== SwitchMissingDefaultSample ===");
        int n = 3;
        switch (n) {
            case 1:
                System.out.println("one");
                break;
        }
            System.out.println("(no output from switch)");
        }
    }