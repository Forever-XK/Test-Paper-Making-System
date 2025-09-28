/**
 * 主程序
 */

import java.util.Scanner;
public class Main {
    private final Scanner scanner;
    private final Users users;
    private final QuestionManager questionmanager;
    private String currUser;
    private Type currType;

    private String getGrade(Type type) {
        switch (type) {
            case primary:
                return "小学";
            case middle:
                return "初中";
            case high:
                return "高中";
            default:
                return "未知";
        }
    }

    public Main() {
        this.scanner = new Scanner(System.in);
        this.users = new Users();
        this.questionmanager = new QuestionManager();
    }

    /**
     * 清屏函数
     */
    private void clearScreen(){
        try{
            String os = System.getProperty("os.name").toLowerCase();
            if(os.contains("win")){
                new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
            }else{
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        }catch(Exception e){
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    @SuppressWarnings("InfiniteLoopStatement")
    public void run() {
        while (true) {
            if(Login()) {
                Exchange();
            }
        }
    }

    /**
     * 用户登录
     * @return 登录是否成功
     */

    private boolean Login() {
        while (true) {
            System.out.print("请输入用户名和密码[空格隔开]或输入‘-1’退出程序: ");
            String input = scanner.nextLine().trim();

            if("-1".equals(input)) {
                System.out.println("程序已退出");
                System.exit(0);
            }

            String[] parts = input.split("\\s+");
            if(parts.length != 2) {
                System.out.println("请输入正确的用户名或密码");
                continue;
            }
            String username = parts[0];
            String password = parts[1];

            Type type = users.verification(username,password);
            if(type != null) {
                currUser = username;
                currType = type;
                System.out.println("欢迎您，" +currUser+"！");
                System.out.println("当前选择为" + getGrade(type) + "出题");
                return true;
            }else {
                System.out.println("请输入正确的用户名或密码");
            }
        }
    }

    private void Exchange() {
        while(true){
            System.out.print("准备生成"+getGrade(currType)
            +"数学题目，请输入生成题目数量[10-30]或输入‘切换为’切换难度或输入‘-1’退出当前用户：");
            String input = scanner.nextLine().trim();

            if(input.startsWith("切换为")) {
                Change(input);
                continue;
            }

            try{
                int number = Integer.parseInt(input);

                if(number==-1){
                    currType = null;
                    currUser = null;
                    clearScreen();
                    System.out.println("当前用户已退出");
                    return;
                }

                if(number<10||number>30){
                    System.out.println("题目数量必须在10-30之间");
                    continue;
                }
               makeAndSaveQuestions(number);
            }catch(NumberFormatException e){
                System.out.println("请输入有效数字");
            }
        }
    }

    /**
     * 切换命令
     * @param input 切换命令
     */

    private void Change(String input) {
        String result=input.substring(3).trim();

        Type newType=null;
        switch (result) {
            case "小学":
                newType = Type.primary;
                break;
            case "初中":
                newType = Type.middle;
                break;
            case "高中":
                newType = Type.high;
                break;
        }

        if(newType==null){
            System.out.println("请输入小学、初中和高中三个选项中的一个");
            return;
        }

        currType=newType;
        System.out.println("成功切换为‘"+getGrade(newType)
                + "’!");
    }

    /**
     * 生成并保存题目（附带查重功能-在makeQuestions方法中实现）
     * @param number 题目数量
     */

    private void makeAndSaveQuestions(int number) {
        QuestionMaker maker = createMaker(currType);
        java.util.Set<String> exQuestions=
                questionmanager.loadQuestions(currUser);

        java.util.List<String> questions=
                maker.makeQuestions(number,exQuestions);

        if(questions.size()<number){
            System.out.println("警告：由于查重限制，实际生成题目数量为：" + questions.size()+"道");
        }

        questionmanager.saveQuestions(currUser,questions);
        System.out.println(questions.size()+"道题目生成完成");
    }

    /**
     * 题目生成
     * @param type 用户类型
     * @return 题目生成
     */

    private QuestionMaker createMaker(Type type) {
        switch (type) {
            case primary:
                return new PrimaryMaker();
            case middle:
                return new MiddleMaker();
            case high:
                return new HighMaker();
            default:
                throw new IllegalArgumentException("未知的输入"+type);
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }
}
