public class SwitchExprMissingYieldSample {

    public static void run(){
        System.out.println("=== SwitchExprMissingYieldSample ===");
        int n = 2;

        String result = switch(n){
            case 1 -> "one";
            case 2 ->{
                System.out.println("two selected");
                // yield がない！
            }
            default->"other";
        };
        System.out.println(result);
    }
}