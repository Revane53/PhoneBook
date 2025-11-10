package com.margarin;

import java.util.*;

public class PhoneBook {
    private final Set<Person> peoples;

    public PhoneBook() {
        peoples = new HashSet<>();
    }

    public void addPerson(String firstName, String lastName, String... phoneNumbers) {

        Set<String> numberToAdd = new HashSet<>();
        for (String phoneNumber : phoneNumbers) {
            if(!isPhoneBookContainsNumber(phoneNumber)) {
                numberToAdd.add(PhonesUtils.normalizePhoneNumber(phoneNumber));
            }
        }

        findPerson(firstName, lastName)
                .ifPresentOrElse(
                        person -> person.addPhoneNumbers(numberToAdd),
                        () -> {
                            Person person = new Person(firstName, lastName);
                            person.addPhoneNumbers(numberToAdd);
                            peoples.add(person);
                        }
                );
    }

    public void addPhoneNumber(String firstName, String lastName,String phoneNumber) {
        if (findPerson(firstName, lastName).isPresent()) {
            addPerson(firstName, lastName, phoneNumber);
        }
    }

    public Optional<Person> getPersonByPhoneNumber(String phoneNumber) {
        String normalized = PhonesUtils.normalizePhoneNumber(phoneNumber);
        return peoples.stream().filter(person -> person.getPhoneNumbers().contains(normalized)).findFirst();
    }

    public Set<String> getPhoneNumbers(String firstName, String lastName) {
        return findPerson(firstName, lastName).orElseThrow(() -> new IllegalArgumentException(
                "Person not found: " + firstName + " " + lastName)).getPhoneNumbers();
    }

    private boolean isPhoneBookContainsNumber(String phoneNumber) {
        return peoples.stream().anyMatch(person -> person.getPhoneNumbers()
                        .contains(PhonesUtils.normalizePhoneNumber(phoneNumber)));
    }

    private Optional<Person> findPerson(String firstName, String lastName) {
        return peoples.stream()
                .filter(p -> p.getLastName().equals(lastName) && p.getFirstName().equals(firstName))
                .findFirst();
    }
}
