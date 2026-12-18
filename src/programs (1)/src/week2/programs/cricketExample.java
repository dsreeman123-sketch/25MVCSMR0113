package week2.programs;

class cricket {
    int overs;

    void bowling() {
        System.out.println("Bumrah is bowling");
    }
}

public class cricketExample {
    public static void main(String[] args) {

        cricket obj = new cricket();

        obj.overs=20;
        obj.bowling();

    }
}
