package com.example.constructorAndInstanceVariable;


// This is a class declaration named Demo.
public class Demo {

    Demo(){//This is a default constructor(no-argument constructor) because it does not accept any parameters.

        int id = 101;//This is a local variable declared inside the constructor.
        String name = "Prathamesh";//This is a local variable declared inside the constructor.

        System.out.println("ID: "+ id);//This statement prints the value of the local variable id.
        System.out.println("Name: "+ name);//This statement prints the value of the local variable name.

    }
//This is an instance method used to display the values of local variables.
    void display(){
        int marks = 90;//This is a local variable declared inside the display method.
        String course = "Java";

        System.out.println("Marks: "+ marks);//This statement prints the value of the local variable marks and course.
        System.out.println("Course: "+ course);
    }

    public static void main(String[] args) {// This is the main method and the entry point of Java program execution.
        Demo d1 = new Demo();//This creates an object of the Demo class and calls the default constructor.
        d1.display();// This calls the display() method using the first object.

        int rollNo = 102;//This is a local variable declared inside the main method.
        String studentName = "ABC";//This is another local variable declared inside the main method.

        System.out.println("Roll No: "+ rollNo);//This statement prints the value of the local variable rollNo and studentName.
        System.out.println("Student Name: "+ studentName);
    }
    
}
