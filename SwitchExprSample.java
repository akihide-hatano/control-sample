public class SwitchExprSample {
    public static void run(){

        System.out.println("=== SwitchExprSample ===");
        int n =2;

        String result = switch(n){
            case 1 -> "one";
            case 2 ->{
                System.out.println("two selected");
                yield "two";
            }
            default->"other";
        };
        System.out.println("result=" + " "+result);
    }
}