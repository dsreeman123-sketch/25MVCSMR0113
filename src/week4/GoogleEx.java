package week4;
class GoogleAccount {
    int id;
    String pwd;
    public int getId() {
        return id;
    }
    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}
public class GoogleEx {

    public static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount(101, "12345");

        System.out.println(obj.getId());
    }
}
