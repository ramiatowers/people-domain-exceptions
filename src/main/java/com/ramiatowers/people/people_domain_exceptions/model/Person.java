package com.ramiatowers.people.people_domain_exceptions.model;

import java.util.Objects;

public class Person {

    private int id;
    private String name;       // "firstName lastName"
    private int age;
    private String occupation;

    public Person(int id, String name, int age, String occupation) {
        this.id = id;
        this.name = name;
        setAge(age); // usa la validación de setAge
        this.occupation = occupation;
    }

    // setAge: lanza error si age < 0
    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age must be >= 0");
        this.age = age;
    }

    // equals(Person): iguala por propiedades excepto id
    public boolean equals(Person other) {
        if (other == null) return false;
        return Objects.equals(this.name, other.name)
                && this.age == other.age
                && Objects.equals(this.occupation, other.occupation);
    }

    // Buenas prácticas: override equals(Object) y hashCode (ignorando id)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person other)) return false;
        return equals(other);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, occupation);
    }

    @Override
    public String toString() {
        return "Person{id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", occupation='" + occupation + '\'' +
                '}';
    }

    // getters / setters básicos
    public int getId() { return id; }
    public void setId(int id) { this.id = id; } // se usa al clonar con nuevo id
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
}
