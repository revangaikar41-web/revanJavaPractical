//This is a package declaration that specifies the package name for the class location.
package com.example.variable;


// This is practical for local variable
public class LocalDemo {
//This is a default constructor(no-argument constructor) because it does not accept any parameters, no return type.
    LocalDemo(){
//These are local variables declared inside the constructor, stored in stack memory, and must be initialized before use.
        int id = 101;
        String name = "Prathamesh";

        System.out.println("ID: "+ id);
        System.out.println("Name: "+ name);
//Once the constructor execution completes, these local variables are destroyed from stack memory.
    }
//This is an instance method used to display the values of local variables.
    void display(){
        int marks = 90;
        String course = "Java";

        System.out.println("Marks: "+ marks);
        System.out.println("Course: "+ course);
    }

    public static void main(String[] args) {
        LocalDemo d1 = new LocalDemo();                     //This is object creation of the LocalDemo class. Here, the constructor is automatically called and creates local variables in stack memory.
        d1.display();                                       //This calls the display() method, which creates a separate copy of its local variables in stack memory.
//These are local variables declared inside the main method and accessed directly by variable name.
        int rollNo = 102;
        String studentName = "ABC";

        System.out.println("Roll No: "+ rollNo);
        System.out.println("Student Name: "+ studentName);

//Local variables do not get default values from JVM, cannot be accessed outside their block, and only the 'final' modifier is applicable.
    }
    
}
