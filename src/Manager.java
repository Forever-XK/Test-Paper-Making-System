import java.util.Set;
import java.util.List;

/**
 * 文件管理接口
 */
public interface Manager {
    /**
     * 保存题目到文件
     * @param username 用户名
     * @param questions 题目列表
     */

    void saveQuestions(String username, List<String> questions);

    /**
     * 加载历史题目用于查查
     * @param username 用户名
     * @return 历史题目集合
     */

    Set<String> loadQuestions(String username);
}
