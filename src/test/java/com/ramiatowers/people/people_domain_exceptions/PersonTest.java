package com.ramiatowers.people.people_domain_exceptions;

import com.ramiatowers.people.people_domain_exceptions.exception.InvalidNameFormatException;
import com.ramiatowers.people.people_domain_exceptions.model.Person;
import com.ramiatowers.people.people_domain_exceptions.service.PersonsList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void setAge_throws_whenNegative() {
        Person p = new Person(1, "Jane Doe", 30, "Engineer");
        assertThrows(IllegalArgumentException.class, () -> p.setAge(-1));
    }

    @Test
    void equals_ignores_id() {
        Person a = new Person(1, "Jane Doe", 30, "Engineer");
        Person b = new Person(99, "Jane Doe", 30, "Engineer");
        assertTrue(a.equals(b));
    }
}

// Second test class in the same file (package-private is fine for JUnit 5)
class PersonsListTest {

    private PersonsList persons;

    @BeforeEach
    void setup() {
        persons = new PersonsList();
        persons.addNew("John Smith", 28, "Designer");
        persons.addNew("Jane Doe", 30, "Engineer");
    }

    @Test
    void findByName_returns_person_on_valid_full_name() {
        Person found = persons.findByName("Jane Doe");
        assertEquals("Jane Doe", found.getName());
        assertEquals(30, found.getAge());
        assertEquals("Engineer", found.getOccupation());
    }

    @Test
    void findByName_throws_on_bad_format() {
        assertThrows(InvalidNameFormatException.class, () -> persons.findByName("SingleName"));
        assertThrows(InvalidNameFormatException.class, () -> persons.findByName("  "));
        assertThrows(InvalidNameFormatException.class, () -> persons.findByName(null));
    }

    @Test
    void findByName_throws_when_not_found_even_if_format_ok() {
        assertThrows(NoSuchElementException.class, () -> persons.findByName("Mark Twain"));
    }

    @Test
    void clone_returns_new_person_with_new_id_and_same_props_except_id() {
        Person original = persons.findByName("John Smith");
        Person copy = persons.clone(original);

        assertNotEquals(original.getId(), copy.getId());
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getAge(), copy.getAge());
        assertEquals(original.getOccupation(), copy.getOccupation());

        // equals ignores id
        assertTrue(original.equals(copy));
    }

    @Test
    void writePersonToFile_writes_and_returns_true() {
        Person person = persons.findByName("John Smith");
        boolean ok = persons.writePersonToFile(person, Path.of("target/person.txt"));
        assertTrue(ok);
    }
}
