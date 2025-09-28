public class MiddleMaker extends QuestionMaker{
    private static final char[] operators = {'+', '-', '*', '/'};

    /**
     * 为式子添加平方或平方根
     * @return 添加平方或平方根后的式子
     */

    @Override

    protected String makeOneQuestion() {
        StringBuilder question = new StringBuilder();
        boolean check = false;

        int count=rand.nextInt(4)+2;
        int squareOrRoot=rand.nextInt(count);

        for(int i=0;i<count;i++){
            if(i>0) {
                char operator = operators[rand.nextInt(operators.length)];
                question.append(" ").append(operator).append(" ");
            }

            int random=randomMaker();

            if(i==squareOrRoot&&!check) {
                if(rand.nextBoolean()) {
                    question.append("pow(").append(random).append(",2)");
                }else{
                    question.append("sqrt(").append(random).append(")");
                }
                check = true;
            }else{
                question.append(random);
            }
        }

        if(!check){
            int random=randomMaker();
            char operator = operators[rand.nextInt(operators.length)];
            if(rand.nextBoolean()) {
                question.append(" ").append(operator).append(" pow(").append(random).append(",2)");
            }else{
                question.append(" ").append(operator).append(" sqrt(").append(random).append(")");
            }
        }
        return question.toString();
    }

    @Override

    protected boolean checkQuestion(String question) {
        return question.contains("pow(") || question.contains("sqrt(");
    }
}
