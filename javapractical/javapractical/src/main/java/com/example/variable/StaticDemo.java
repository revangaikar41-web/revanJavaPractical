package com.example.variable;

// This is practical for static variable
public class StaticDemo {

//This is a static variable declared inside the class but outside the method or constructor. 
//It is shared among all instances of the Employee class.
    static String college ="ICEM";
    int id;//This is an instance variable declared inside the class but outside any method or constructor.

    StaticDemo(){//This is default constructor.
        
        System.out.println("Default constructor");//This statement prints a message when the default constructor is called.
    }
//This is a parameterized constructor because it accepts one parameter.
    StaticDemo(int id){
        this.id = id; // This assigns the constructor parameter to the instance variable.
        System.out.println("Parameterized constructor");// This statement prints a message when the parameterized constructor is called.
    }

    void display(){/// This is an instance method used to display student details.
        System.out.println("ID: "+ id);// This prints the instance variable id of the current object.
        System.out.println("College: "+ college);// // This prints the static variable college shared by all objects.

    }

    public static void main(String[] args){//This is the main method and the entry point of Java program execution.
        System.out.println("College: "+ StaticDemo.college);//This accesses the static variable using the class name.
        StaticDemo e1 = new StaticDemo();//This creates the first Employee object and calls the default constructor.
        e1.id = 101; // This assigns 101 to the instance variable of the first object.
        e1.display();//This calls the display() method using the first object.

        StaticDemo e2 = new StaticDemo(102);// This creates the second Student object and calls the parameterized constructor.
        e2.display();//This calls the display() method using the second object.
        StaticDemo.college = "ICEM College";//This changes the shared static variable using the class name.
        e1.display();// This displays the updated static variable value for the first object.
        e2.display();// This displays the updated static variable value for the second object.
        
    }

    
}
