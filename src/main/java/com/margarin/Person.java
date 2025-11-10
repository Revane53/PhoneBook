package com.margarin;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Person {
    private String firstName;
    private String lastName;
    private Set<String> phoneNumbers;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Set<String> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void addPhoneNumber(String phoneNumber) {
        if(phoneNumbers == null) {
            phoneNumbers = new HashSet<>();
        }
        phoneNumbers.add(phoneNumber);
    }

    public void addPhoneNumbers(Set<String> phoneNumbers) {
        if(this.phoneNumbers == null) {
            this.phoneNumbers = new HashSet<>();
        }
        this.phoneNumbers.addAll(phoneNumbers);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;

        return Objects.equals(firstName, person.firstName)&&
                Objects.equals(lastName, person.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }

}
