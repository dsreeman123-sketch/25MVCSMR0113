package week5;
class Worker{
    int id;
    String name;
    public int getId() {
        return id;
    }
    public Worker(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
public class ToStringExample {
    public static void main(String[] args) {
        Worker obj=new Worker(101,"Dev");
        System.out.println(obj);
    }
}