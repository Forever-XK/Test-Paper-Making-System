import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuestionManager implements Manager {
    private static final String QUESTIONS_FILE = "questions";

    @Override
    public void saveQuestions(String username, List<String> questions) {
        File userFile = new File(QUESTIONS_FILE+File.separator+username);
        if (!userFile.exists()) {
            if(!userFile.mkdirs()){
                System.err.println("创建目录失败: " + userFile.getPath());
                return; // 或者抛出异常
            }
        }

        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss"))
                +".txt";
        File questionsFile = new File(userFile,fileName);

        try(PrintWriter writer=new PrintWriter(new FileWriter(questionsFile))) {
            for (int i = 0; i < questions.size(); i++) {
                writer.println((i + 1) + ". " + questions.get(i));
                if (i < questions.size() - 1) {
                    writer.println();
                }
            }
            System.out.println("文件已保存至：" + questionsFile.getPath());
        } catch (IOException e){
            System.err.println("保存文件失败: " + e.getMessage());
        }
    }

    @Override
    public Set<String> loadQuestions(String username){
        Set<String> questions = new HashSet<>();
        File userFile = new File(QUESTIONS_FILE+File.separator+username);

        if(!userFile.exists()||!userFile.isDirectory()) {
            return questions;
        }

        File[] files = userFile.listFiles((dir, name) -> name.endsWith(".txt"));
        if(files==null) {
            return questions;
        }
        for (File file : files) {
            try(BufferedReader reader=new BufferedReader(new FileReader(file))){
                String line;
                while((line= reader.readLine())!=null){
                    line = line.trim();
                    if(line.matches("\\d+\\.\\s+.*")){
                        String question = line.substring(line.indexOf('.') + 1).trim();
                        questions.add(question);
                    }
                }
            }catch(IOException e){
                System.err.println("读取文件失败: " + file.getName() + " - " + e.getMessage());
            }
        }
        return questions;
    }
}
