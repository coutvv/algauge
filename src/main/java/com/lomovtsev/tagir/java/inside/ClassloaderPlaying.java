package com.lomovtsev.tagir.java.inside;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class ClassloaderPlaying {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        ClassLoader loader = new ClassLoader() {
            @Override
            public Class<?> loadClass(String name) throws ClassNotFoundException {
                if (name.contains("MyRunnable")) {
                    try (var stream = MyRunnable.class.getResourceAsStream("MyRunnable.class")) {
                        var classData = stream.readAllBytes();
                        return defineClass(name, classData, 0, classData.length);
                    } catch (IOException e) {
                        throw new ClassNotFoundException();
                    }
                }
                return super.loadClass(name);
            }
        };
        Runnable orig = new MyRunnable();
        orig.run();
        Class<?> loadedClass = loader.loadClass("com.lomovtsev.tagir.java.inside.MyRunnable");
        Runnable loaded = loadedClass.asSubclass(Runnable.class).getConstructor().newInstance();
        loaded.run();

        System.out.println(orig.getClass());
        System.out.println(loaded.getClass());

        System.out.println(orig.getClass().getClassLoader());
        System.out.println(loaded.getClass().getClassLoader());
        System.out.println(loaded instanceof MyRunnable);
    }
}

