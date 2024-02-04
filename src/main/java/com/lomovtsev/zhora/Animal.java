package com.lomovtsev.zhora;

import java.util.Iterator;
import java.util.List;

public interface Animal {

    void breathe() throws Exception;

    void eat();

}


class Worm implements Animal {

    @Override
    public void breathe() {

    }

    @Override
    public void eat() {
        throw new AnimalException();
    }

    public static void main(String[] args) throws Exception {

        Animal worm = new Worm();

        worm.breathe();
        worm.eat();
        System.out.println("some text");
    }
}

class AnimalException extends RuntimeException {

}


abstract class AirAnimal {

    protected int mass;

    public AirAnimal(long mass) {

    }

    void breath() {
        // use lungs
    }

    abstract void fly();

    abstract void kill(AirAnimal animal);
}

class SmallAnimal {

}

@GodCreature
class Dyatel extends AirAnimal implements Animal {

    Dyatel() {
        this(300L);
        this.eat();
    }

    Dyatel(Long mass) {
        super(mass);
    }

    @Override
    public void breathe() {

    }

    @Override
    public void eat() {

    }

    @Override
    void fly() {

    }

    @Override
    void kill(AirAnimal animal) {
        animal.kill(this);
    }

    @Override
    public int hashCode() {
        return mass;
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Dyatel) || obj.hashCode() != this.hashCode()) {
            return false;
        }
        Dyatel dyatel = (Dyatel) obj;
        return this.mass == dyatel.mass;
    }

    public static void main(String[] args) {
//        Animal dyatel1 = new Dyatel();
//
//        Animal dyagtl2 = new Dyatel();
//
//        System.out.println(dyatel1 == dyagtl2);
//        System.out.println(dyatel1.equals(dyagtl2));

        var list = List.of("1", "2");
        for (String elem : list) {
            System.out.println(elem);
        }

        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {
            var elem = iterator.next();
            System.out.println(elem);
        }
    }

    private static void sys(boolean b) {
    }
}



