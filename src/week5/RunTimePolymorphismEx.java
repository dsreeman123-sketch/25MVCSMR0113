package week5;
class VaishnaviDad{
    void laddu(){
        System.out.println("VaishnaviDad Won");
    }
}
class Vaishnavi extends VaishnaviDad{
    @Override
    void laddu() {
        System.out.println("Vaishnavi");
    }
    void jumka(){
        System.out.println("Lakme Jumka");
    }
}
public class RunTimePolymorphismEx {
    public static void main(String[] args) {
//        VaishnaviDad obj1 = new VaishnaviDad();
//        Vaishnavi obj2 = new Vaishnavi();

        VaishnaviDad obj = new Vaishnavi();
        Vaishnavi obj2 = new Vaishnavi();
                obj2.jumka();
    }
}
/*
VaishnaviDad obj = new Vaishnavi();
reference          actual object
 */