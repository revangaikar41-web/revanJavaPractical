//This is a package declaration that specifies the package name for the class location.
package com.example.variable;

// This is practical for static variable
public class StaticDemo {


    static String college ="ICEM";
    int id;

    StaticDemo(){
        
        System.out.println("Default constructor");
    }
//This is a parameterized constructor because it accepts one parameter.
    StaticDemo(int id){
        this.id = id;
        System.out.println("Parameterized constructor");
    }
// This is an instance method used to display student details.
    void display(){
        System.out.println("ID: "+ id);
        System.out.println("College: "+ college);

    }

    public static void main(String[] args){
        System.out.println("College: "+ StaticDemo.college);         //Static variable can be accessed directly using the class name even before creating any object.

        StaticDemo e1 = new StaticDemo();                            //This is object creation of the StaticDemo class. Here, the default constructor is automatically called.
        e1.id = 101;
        e1.display();

        StaticDemo e2 = new StaticDemo(102);                      //This is another object creation for the StaticDemo class. Here, the parameterized constructor is automatically called.
        e2.display();
        StaticDemo.college = "ICEM College";                          //Modifying the static variable using the class name; since only a single copy exists, this change reflects across all objects.
        e1.display();
        e2.display();


        //Static variables get memory at class loading time, maintain a single shared copy for all objects, and any change made to it is reflected in all objects.
        
    }

    
}
