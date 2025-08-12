import java.util.*;

class Person{
    String name;
    int age;
    int marks;

    Person(String name, int age, int marks){    // Constructor of Person class 
        this.name = name ;
        this.age = age;
        this.marks = marks;
    }

    @Override                                        // Make override to use toString method 
    public String toString(){
        return name + " (" + age + ") " + marks;

    }

}
public class PersonSort {
    public static void main(String[] args) {
        Person[] people = {
            new Person("Vidhi",20,67), 
            new Person("yoyo", 19,76)
        };

        Arrays.sort(people, (a,b) -> a.age - b.age);      //To sort array based on age 
        System.out.println("Sorted Data is: " + Arrays.toString(people));
    }
    
}
