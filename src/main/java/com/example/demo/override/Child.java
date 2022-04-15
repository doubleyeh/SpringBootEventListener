package com.example.demo.override;

/**
 * @author Administrator
 */
public class Child extends Base {

    public long sum(long a, long b) {
        System.out.println("Class Child func");
        return a + b;
    }

    public static void main(String[] args) {
        Child child = new Child();
        System.out.println(child.sum(2,3));
    }
}
