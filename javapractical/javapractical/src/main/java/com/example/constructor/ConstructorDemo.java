package com.example.constructor;

public class ConstructorDemo {
    int rollno;
    String name;

    ConstructorDemo(){
        rollno = 100;
        name = "default student";

    }

    ConstructorDemo(int rollno , String name){
        this.name = name;
        this. rollno = rollno;

    }
    public static void main(String[] args){
        ConstructorDemo s0 = new ConstructorDemo();
        ConstructorDemo s1 = new ConstructorDemo(101 , "durga");
        ConstructorDemo s2 = new ConstructorDemo(102 , "raghu");

        System.out.println(s0.name + " " + s0.rollno);
        System.out.println(s1.name + " " + s1.rollno);
        System.out.println(s2.name + " " + s2.rollno);

    }

}
