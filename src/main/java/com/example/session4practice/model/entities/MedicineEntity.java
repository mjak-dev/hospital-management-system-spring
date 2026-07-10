package com.example.session4practice.model.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.io.Serializable;

@Entity
@Table(name = "Medicine_tbl")
public class MedicineEntity implements Serializable {

    @Id
    @GeneratedValue
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "usage")
    private String usage;

    @Column(name = "cost")
    private long cost;


    public MedicineEntity() {
    }

    public MedicineEntity(String name, String usage, long cost) {
        this.name = name;
        this.usage = usage;
        this.cost = cost;
    }

    public MedicineEntity(long id, String name, String usage, long cost) {
        this.id = id;
        this.name = name;
        this.usage = usage;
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

    public String getUsage() {
        return usage;
    }

    public void setUsage(String usage) {
        this.usage = usage;
    }

    public long getCost() {
        return cost;
    }

    public void setCost(long cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "MedicineEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", usage='" + usage + '\'' +
                ", cost=" + cost +
                '}';
    }
}
