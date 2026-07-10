package com.example.session4practice.model.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "Medical_operation_tbl")
public class MedicalOperationEntity implements Serializable {

    @Id
    @GeneratedValue
    private long id;
    @Column
    private String name;
    @Column
    private String description;
    @Column
    private String sicknessType;
    @Column
    @Basic
    private Date date;
    @Column
    private long cost;

    public MedicalOperationEntity() {
    }

    public MedicalOperationEntity(String name, String description, String sicknessType, Date date, long cost) {
        this.name = name;
        this.description = description;
        this.sicknessType = sicknessType;
        this.date = date;
        this.cost = cost;
    }

    public MedicalOperationEntity(long id, String name, String description, String sicknessType, Date date, long cost) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sicknessType = sicknessType;
        this.date = date;
        this.cost = cost;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSicknessType() {
        return sicknessType;
    }

    public void setSicknessType(String sicknessType) {
        this.sicknessType = sicknessType;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public long getCost() {
        return cost;
    }

    public void setCost(long cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "MedicalOperationEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", sicknessType='" + sicknessType + '\'' +
                ", date=" + date +
                ", cost=" + cost +
                '}';
    }
}
