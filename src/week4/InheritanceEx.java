package week4;
class Srimannarayana {
    int height() {
        return 510;
    }
}
class Vaishnavi extends Srimannarayana {
    int height() {
        return 6;
    }

}
public class InheritanceEx {
    public static void main(String[] args) {
        Vaishnavi obj = new Vaishnavi();
        System.out.println(obj.height());
    }
}