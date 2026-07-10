package com.example.session4practice.model.entities;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "Doctor_tbl")
public class DoctorEntity implements Serializable {

    @Id
    @GeneratedValue
    private long id;

    @OneToOne
    private PersonalInfoEntity personalInfo;

    public DoctorEntity() {
    }

    public DoctorEntity(PersonalInfoEntity personalInfo) {
        this.personalInfo = personalInfo;
    }

    public DoctorEntity(long id, PersonalInfoEntity personalInfo) {
        this.id = id;
        this.personalInfo = personalInfo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PersonalInfoEntity getPersonalInfo() {
        return personalInfo;
    }

    public void setPersonalInfo(PersonalInfoEntity personalInfo) {
        this.personalInfo = personalInfo;
    }

    @Override
    public String toString() {
        return "DoctorEntity{" +
                "id=" + id +
                ", personalInfo=" + personalInfo +
                '}';
    }
}
