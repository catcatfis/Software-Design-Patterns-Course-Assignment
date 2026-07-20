package l;

public class AccessValidator {
    public boolean validate(String userId) {
        System.out.println("正在进行身份验证，用户ID：" + userId);
        if (userId != null && !userId.isEmpty()) {
            System.out.println("身份验证通过！");
            return true;
        } else {
            System.out.println("身份验证失败！非法用户！");
            return false;
        }
    }
}
