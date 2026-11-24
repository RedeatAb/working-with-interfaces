

package com.pluralsight;

public class Person {

    private String firstName;
    private String lastName;
    private int age;

    // Constructor
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }

    // How a Person prints
    @Override
    public String toString() {
        return lastName + ", " + firstName + " (" + age + ")";
    }
}