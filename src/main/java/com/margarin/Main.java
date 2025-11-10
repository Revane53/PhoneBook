package com.margarin;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.addPerson("Bob", "Marly", "+79876543221");
        phoneBook.addPerson("Bob", "Marly", "+79876543222");
        phoneBook.addPhoneNumber("Bob", "Marly", "+79876543222");
        phoneBook.addPerson("Bob2", "Marly2", "+79876543223");
        phoneBook.addPhoneNumber("Bob", "Marly", "+79876543223");
        phoneBook.addPhoneNumber("Bob", "Marly", "+79876543224");

        for (var tmp : phoneBook.getPhoneNumbers("Bob", "Marly")) {
            System.out.println(tmp);
        }
    }
}