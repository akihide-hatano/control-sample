public class Main {
    public static void main(String[] args) {
        //if文の分岐
        IfSample.run();
        IfElseSample.run();
        IfElseIfSample.run();

        //switch文
        SwitchStmtSample.run();
        SwitchMissingBreakSample.run();
        SwitchMissingDefaultSample.run();

        //
        SwitchExprSample.run();
        // これはコンパイルエラー例なので、試したい時だけ有効化
        SwitchExprMissingDefaultSample.run();

        // これはコンパイルエラー例なので、試したい時だけ有効化
        SwitchExprMissingYieldSample.run();
    }
}