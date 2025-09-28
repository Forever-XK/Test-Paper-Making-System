import java.util.HashMap;
import java.util.Map;

public class Users {
    private static final Map<String,String> users = new HashMap<>();
    static {
        users.put("张三1","123");
        users.put("张三2","123");
        users.put("张三3","123");

        users.put("李四1","123");
        users.put("李四2","123");
        users.put("李四3","123");

        users.put("王五1","123");
        users.put("王五2","123");
        users.put("王五3","123");
    }

    /**
     * 用户认证
     * @param username 用户名
     * @param password 密码
     * @return 用户类型，认证失败返回null
     */

    public Type verification(String username,String password) {
        if(!users.containsKey(username)||!users.get(username).equals(password)) {
            return null;
        }

        if(username.startsWith("张三")){
            return Type.primary;
        }else if(username.startsWith("李四")){
            return Type.middle;
        }else if(username.startsWith("王五")){
            return Type.high;
        }
        return null;
    }
}
