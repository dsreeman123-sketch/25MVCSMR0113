package week4;

class GrandMother {
    void chubby() {
        System.out.println("chubbiness");
    }
}

class Mother extends GrandMother {

}

class VaishnaviFamily  extends Mother {
    void chubby() {
        System.out.println("More chubbiness");
    }
}

public class FamilyEx {
    public static void main(String[] args) {
        VaishnaviFamily obj = new VaishnaviFamily();
        obj.chubby();
    }
}