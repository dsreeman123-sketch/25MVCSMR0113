package week2.programs;

class Baby {
    String name;
    int age;

    Baby(String name){
        this.name=name;
    }

    void cry(){
        System.out.println("Baby is crying");
    }

}

public class BabyExample {
    public static void main(String[] args) {

        Baby obj = new Baby("bhavana");
        System.out.println(obj.name);


    }
}
