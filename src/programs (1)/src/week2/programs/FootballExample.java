package week2.programs;

class Football {
    Football() {
        System.out.println("constructor is called");

    }
    int players;

    void kick() {
        System.out.println("playing");
    }

}

public class FootballExample {
    public static void main(String[] args) {

        Football obj = new Football();
        obj.kick();
    }
}
