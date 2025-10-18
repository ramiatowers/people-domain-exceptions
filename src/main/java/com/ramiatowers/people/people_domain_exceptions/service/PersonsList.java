package com.ramiatowers.people.people_domain_exceptions.service;

import com.ramiatowers.people.people_domain_exceptions.exception.InvalidNameFormatException;
import com.ramiatowers.people.people_domain_exceptions.model.Person;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class PersonsList {

    private final List<Person> people = new ArrayList<>();
    private final AtomicInteger idSequence = new AtomicInteger(1);

    public PersonsList() { }

    public PersonsList(Collection<Person> initial) {
        if (initial != null) {
            people.addAll(initial);
            int maxId = initial.stream().mapToInt(Person::getId).max().orElse(0);
            idSequence.set(Math.max(1, maxId + 1));
        }
    }

    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    /** Formato requerido: "firstName lastName" (dos tokens separados por espacio). */
    public Person findByName(String name) {
        if (!isValidFullName(name)) {
            throw new InvalidNameFormatException("Name must be formatted as 'firstName lastName'");
        }
        return people.stream()
                .filter(p -> Objects.equals(p.getName(), name))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Person not found: " + name));
    }

    /** Clona una persona con nuevo id (no se añade automáticamente a la lista). */
    public Person clone(Person original) {
        if (original == null) throw new IllegalArgumentException("Original person cannot be null");
        return new Person(
                idSequence.getAndIncrement(),
                original.getName(),
                original.getAge(),
                original.getOccupation()
        );
    }

    /** Escribe el toString() de la persona a un archivo. Devuelve true/false según éxito. */
    public boolean writePersonToFile(Person person, Path filePath) {
        try {
            Files.writeString(filePath, person.toString() + System.lineSeparator());
            return true;
        } catch (IOException e) {
            System.err.println("Failed to write person to file: " + e.getMessage());
            return false;
        }
    }

    /** Helper para poblar la lista. */
    public Person addNew(String name, int age, String occupation) {
        Person p = new Person(idSequence.getAndIncrement(), name, age, occupation);
        people.add(p);
        return p;
    }

    private boolean isValidFullName(String name) {
        if (name == null) return false;
        String trimmed = name.trim();
        return trimmed.matches("^[^\\s]+\\s+[^\\s]+$");
    }
}
