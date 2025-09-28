import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public abstract class QuestionMaker {
    protected Random rand = new Random();
    protected static final int MAX_QUESTIONS = 100;

    /**
     * 生成随机数
     * @return 1-100的随机数
     */

    protected int randomMaker(){
        return rand.nextInt(100)+1;
    }

    /**
     * 生成指定数量的题目并查重
     * @param number 题目数量
     * @param exQuestions 题目集合
     * @return 生成的不重复题目列表
     */

    public List<String> makeQuestions(int number,Set<String> exQuestions) {
        List<String> questions=new ArrayList<>();
        int sum=0;

        while(questions.size()<number&&sum<MAX_QUESTIONS) {
            String question=makeOneQuestion();
            if(checkQuestion(question)&&!exQuestions.contains(question)){
                questions.add(question);
                exQuestions.add(question);
            }
            sum++;
        }
        return questions;
    }

    /**
     * 生成单个题目
     * @return 题目
     */

    protected abstract String makeOneQuestion();

    /**
     * 验证题目是否符合要求
     * @param question 题目
     * @return 是否符合要求
     */

    protected abstract boolean checkQuestion(String question);

}
