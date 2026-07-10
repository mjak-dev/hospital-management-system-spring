package com.example.session4practice.model.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "Personal_info_tbl")
public class PersonalInfoEntity implements Serializable {

    @Id
    @GeneratedValue
    private long id;

    @Column
    private String name;

    @Column
    @Basic
    private int age;

    @Basic
    private Date birthdate;

    public PersonalInfoEntity() {
    }

    public PersonalInfoEntity(String name, int age, Date birthdate) {
        this.name = name;
        this.age = age;
        this.birthdate = birthdate;
    }

    public PersonalInfoEntity(long id, String name, int age, Date birthdate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.birthdate = birthdate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    @Override
    public String toString() {
        return "PersonalInfoEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", birthdate=" + birthdate +
                '}';
    }
}
