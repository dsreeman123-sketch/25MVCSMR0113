package week2.programs;

class Vishma{

    Vishma(){
        System.out.println("constructor is called");
    }
    int students;
    int teachers;

    void teaching(){
        System.out.println(teachers);
    }
}

public class MallaReddyExample {
    public static void main(String[] args) {
        Vishma college = new Vishma();
        college.teachers=55;

        college.teaching();
    }
}
