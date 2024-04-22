package com.lomovtsev.tagir.concurrency.collections;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionHelloWorld {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Constructor<Hello> constructor = Hello.class.getDeclaredConstructor(String.class);
        Hello world = constructor.newInstance("world");
        Method greet = Hello.class.getDeclaredMethod("greet");
        greet.setAccessible(true);
        greet.invoke(world);
    }

}

class Hello {
    final String name;

    Hello(String name) {
        this.name = name;
    }

    private void greet() {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) throws Throwable {
        MethodHandles.Lookup lookup = Hello.getLookup();
        MethodHandle ctor = lookup.findConstructor(Hello.class, MethodType.methodType(void.class, String.class));
        Hello world = (Hello) ctor.invoke("world");
        MethodHandle greet = lookup.findSpecial(Hello.class, "greet", MethodType.methodType(void.class), Hello.class);
        greet.invoke(world);
    }

    static MethodHandles.Lookup getLookup() {
        return MethodHandles.lookup();
    }
}
