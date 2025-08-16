package com.deepmodi;

public class HelloWorldImpl implements HelloWorld{
    @Override
    public String sayHello(String name) {
        return "Hello " + name + " from OSGi Bundle!";
    }

    @Override
    public String info() {
        return "Simple Hello Service - Version 1.0.0";
    }
}
