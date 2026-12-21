//This is a package declaration that specifies the package name for the  class location.
package com.example.variable;

// This is practical for instance variable
public class InstanceDemo {
    //this is the instance variable declare inside the class but outside the method or constuctor
    int id ;
    String name;

//This is a default constructor(no-argument constructor) its call at object creation time, no return type.
    InstanceDemo(){
        //id = 101;
        //name = "Prathamesh";

        System.out.println("Default constructor");
        //This statement prints a message when the default constructor is called.
    }
    //This is a parameterized constructor because it accepts two parameters: id and name.we can initialize in object creation time.
    InstanceDemo(int id , String name){

        this.id = id;
        this.name = name;

        System.out.println("Parameterized constructor");
    }
    void display(){  //This is an instance method used to display the values of instance variables.

        System.out.println(id);
        System.out.println(name);
        

    }
        public static void main(String[] args) {    // This is the main method and the entry point of Java program execution.
            //System.out.println("ID: "+ id);
        InstanceDemo s1 = new InstanceDemo();       //This is object creation of the student class. Here, the default constructor is automatically called. With the new keyword object created in heap memory and with the help of the s1 reference variable, we can access the student class variable method.
        s1.display();
        System.out.println("ID: "+ s1.id);
        InstanceDemo s2 = new InstanceDemo();          //This is another object creation for the student class. Here again, the default constructor is automatically called. With the new keyword one more separate object is created at heap memory and, with the help of the s2 reference variable, we can access the student class variable method.
        s2.id = 102;
        s2.name = "ABC";
        s2.display();
        s1.display();
        InstanceDemo s3 = new InstanceDemo(103,"XYZ");        //This is another object creation for a student class. Here the respective parameterized constructor is automatically called. With the new keyword, one more separate object is created at heap memory and, with the help of the s2 reference variable, we can access the student class variable method.
        s3.display();  
        s1=s2;   //both variables share access to the exact same object in heap memory
        System.out.println("ID: "+ s1.id);
            System.out.println("ID: "+ s2.id);

     //s1, s2, s3 object references have separate object copies in the heap area, and if you change any instance variable value with the respective object values are changed object to object.
        }
    }




    

