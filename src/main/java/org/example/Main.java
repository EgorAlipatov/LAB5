package org.example;

public class Main {
    public static void main(String[] args) {

        Injector<SomeBean> injector = new Injector<>();
        SomeBean sb = injector.inject(new SomeBean());
        Class<?> objClass_old = sb.getClass();
        System.out.println(objClass_old);
        sb.foo();


    }
}