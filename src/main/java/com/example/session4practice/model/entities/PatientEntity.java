package com.example.session4practice.model.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Patient_tbl")
public class PatientEntity implements Serializable {

    @Id
    @GeneratedValue
    private long id;

    @OneToOne
    private PersonalInfoEntity personalInfo;

    @Column
    private Date dateOfHospitalization;

    @OneToMany
    private List<MedicalOperationEntity> medicalOperations = new ArrayList<>();

    @Column
    private long costUntilNow;

    @OneToOne
    private SicknessTypeEntity sicknessType;

    @OneToOne
    private DoctorEntity doctor;

    @OneToMany
    private List<MedicineEntity> usedMedicines;

    public PatientEntity() {
    }

    public PatientEntity(PersonalInfoEntity personalInfo, Date dateOfHospitalization, List<MedicalOperationEntity> medicalOperations, long costUntilNow, SicknessTypeEntity sicknessType, DoctorEntity doctor, List<MedicineEntity> usedMedicines) {
        this.personalInfo = personalInfo;
        this.dateOfHospitalization = dateOfHospitalization;
        this.medicalOperations = medicalOperations;
        this.costUntilNow = costUntilNow;
        this.sicknessType = sicknessType;
        this.doctor = doctor;
        this.usedMedicines = usedMedicines;
    }

    public PatientEntity(long id, PersonalInfoEntity personalInfo, Date dateOfHospitalization, List<MedicalOperationEntity> medicalOperations, long costPerNow, SicknessTypeEntity sicknessType, DoctorEntity doctor, List<MedicineEntity> usedMedicine) {
        this.id = id;
        this.personalInfo = personalInfo;
        this.dateOfHospitalization = dateOfHospitalization;
        this.medicalOperations = medicalOperations;
        this.costUntilNow = costPerNow;
        this.sicknessType = sicknessType;
        this.doctor = doctor;
        this.usedMedicines = usedMedicine;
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

    public Date getDateOfHospitalization() {
        return dateOfHospitalization;
    }

    public void setDateOfHospitalization(Date dateOfHospitalization) {
        this.dateOfHospitalization = dateOfHospitalization;
    }

    public List<MedicalOperationEntity> getMedicalOperations() {
        return medicalOperations;
    }

    public void setMedicalOperations(List<MedicalOperationEntity> medicalOperations) {
        this.medicalOperations = medicalOperations;
    }

    public long getCostUntilNow() {
        return costUntilNow;
    }

    public long calculateCostPerNow() {
        //medical operations
        long operationsCost = medicalOperations.stream().map(medicalOperationEntity -> medicalOperationEntity.getCost())
                .reduce((sumCost, nextCost) -> sumCost+nextCost)
                .get();

        //medicines
        long medicinesCost = usedMedicines.stream().map(medicineEntity -> medicineEntity.getCost())
                .reduce((beforeCost,cost) -> beforeCost+cost)
                .get();

        this.costUntilNow =  medicinesCost + operationsCost;
        return costUntilNow;
    }

    public SicknessTypeEntity getSicknessType() {
        return sicknessType;
    }

    public void setSicknessType(SicknessTypeEntity sicknessType) {
        this.sicknessType = sicknessType;
    }

    public DoctorEntity getDoctor() {
        return doctor;
    }

    public void setDoctor(DoctorEntity doctor) {
        this.doctor = doctor;
    }

    public List<MedicineEntity> getUsedMedicines() {
        return usedMedicines;
    }

    public void setUsedMedicines(List<MedicineEntity> usedMedicine) {
        this.usedMedicines = usedMedicine;
    }

    @Override
    public String toString() {
        return "PatientEntity{" +
                "id=" + id +
                ", personalInfo=" + personalInfo +
                ", dateOfHospitalization=" + dateOfHospitalization +
                ", medicalOperations=" + medicalOperations +
                ", costUntilNow=" + costUntilNow +
                ", sicknessType=" + sicknessType +
                ", doctor=" + doctor +
                ", usedMedicines=" + usedMedicines +
                '}';
    }
}
