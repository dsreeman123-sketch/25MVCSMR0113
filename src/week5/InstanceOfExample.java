package week5;
class Ammamma {
}
class Amma extends Ammamma {
}
class Son extends Amma {
}
public class InstanceOfExample {
    public static void main(String[] args) {
        Son obj = new Son();
        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Son);
        /* used to check
        instance is an operator
         */
        Ammamma obj1 = new Amma();
        System.out.println(obj1 instanceof Son);
        System.out.println(obj1 instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);
    }
}
/*
instance is an operator used to check whether an object belongs to a particular class,subclass,
or implements a particular interface.
instance of check the actual type,not just reference variable type
 */