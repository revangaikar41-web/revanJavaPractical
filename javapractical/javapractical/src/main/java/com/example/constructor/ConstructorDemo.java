//This is a package declaration that specifies the package name for the class location.
package com.example.constructor;


//This is practical for constructor
public class ConstructorDemo {
    int rollno;
    String name;


    //This is a default constructor(no-argument constructor) its call at object creation time, no return type.
    ConstructorDemo(){
        rollno = 100;
        name = "default student";

    }

    //This is a parameterized constructor because it accepts two parameters: rollno and name. We can initialize in object creation time.
    ConstructorDemo(int rollno , String name){
        this.name = name;                         //this keyword refers to the current object and differentiates instance variables from parameters
        this. rollno = rollno;

    }
    public static void main(String[] args){
        ConstructorDemo s0 = new ConstructorDemo();                                   //This is object creation of ConstructorDemo class. Here, the no-argument constructor is automatically called. With the new keyword object created in heap memory and with the help of the s0 reference variable, we can access the class variables.
        ConstructorDemo s1 = new ConstructorDemo(101 , "durga");          //This is another object creation for ConstructorDemo class. Here the respective parameterized constructor is automatically called. With the new keyword, one more separate object is created at heap memory and, with the help of the s1 reference variable, we can access the class variables.
        ConstructorDemo s2 = new ConstructorDemo(102 , "raghu");          //This is another object creation for ConstructorDemo class. Here again the parameterized constructor is automatically called. With the new keyword, one more separate object is created at heap memory and, with the help of the s2 reference variable, we can access the class variables.

        System.out.println(s0.name + " " + s0.rollno);
        System.out.println(s1.name + " " + s1.rollno);
        System.out.println(s2.name + " " + s2.rollno);

    //s0, s1, s2 object references have separate object copies in the heap area, and each object holds its own values initialized by its respective constructor.

    }

}
