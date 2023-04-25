package interview.generics;

import java.util.ArrayList;
import java.util.List;

public class GenericMain {
    public static void main(String[] args) {
        List<Child> childList = new ArrayList<>();
        childList.add(new Child());
        childList.forEach(Parent::print);
    }

    static class Parent {
        public void print() {
            System.out.println("parent");
        }
    }

    static class Child extends Parent {
        @Override
        public void print() {
            System.out.println("child");

        }
    }
}
