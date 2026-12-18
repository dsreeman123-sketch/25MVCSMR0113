package week2.programs;

class ChatBundar{

    ChatBundar() {
        System.out.println("constructor is calledno");
    }
    int puri;
    int katlet;

    void katletMaking(){
        System.out.println(katlet);
    }

    void puriMaking(){
        System.out.println(puri);
    }
}

public class panipuriExample {
    public static void main(String[] args) {

        ChatBundar obj = new ChatBundar();
        obj.puri = 10;
        obj.katlet = 20;
        obj.katletMaking();
        obj.puriMaking();

    }
}
