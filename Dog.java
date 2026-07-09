/*
Object oriented programming Lab 4 question 1

Complete the Dog class by
1.	Declaring two private instance variables, String name and int age
2.	Writing the constructor method with two input parameters, for name and age 
3.	Writing get methods for all instance variables.
4.	Writing the method int inPersonYears() to compute and return the age of the dog in person-years, which is seven times the dog’s age
Complete the main method by
1.	Using new to create a Dog instance with constructor input "Fido" and 5 
2.	Printing the instance variables in standard output formatting
3.	Printing the return value of int inPersonYears() in standard output formatting
For example:
Test	Result
Dog.main(new String[]{});	name = Fido
age = 5
inPersonYears = 35

Dog myDog = new Dog("Doggo",100);
System.out.println(myDog.getName());
System.out.println(myDog.getAge());	Doggo
100

Dog myDog = new Dog("Doggo",3);
System.out.println(myDog.getName());
System.out.println(myDog.getAge());	Doggo
3

//Testing inPersonYears()
Dog dog = new Dog("Dog", 2);
System.out.println(dog.inPersonYears());	14




public class Dog 
{
	//declare instance variables
	
	//write constructor
	
   //write get methods
   
   //write inPersonYears method
	
	public static void main(String[] args)
	{
	   //instantiate Dog object
	}
}
*/


public class Dog {
    // Private instance variables
    private String name;
    private int age;

    // Constructor method
    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Get methods for instance variables
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Method to compute age in person-years
    public int inPersonYears() {
        return age * 7;
    }

    // Main method
    public static void main(String[] args) {
        // Create a Dog instance with "Fido" and 5
        Dog myDog = new Dog("Fido", 5);

        // Print instance variables
        System.out.println("name = " + myDog.getName());
        System.out.println("age = " + myDog.getAge());

        // Print age in person-years
        System.out.println("inPersonYears = " + myDog.inPersonYears());

        // Additional testing examples
        Dog dog1 = new Dog("Doggo", 100);
        System.out.println(dog1.getName());
        System.out.println(dog1.getAge());

        Dog dog2 = new Dog("Doggo", 3);
        System.out.println(dog2.getName());
        System.out.println(dog2.getAge());

        Dog dog3 = new Dog("Dog", 2);
        System.out.println(dog3.inPersonYears());
    }
}
