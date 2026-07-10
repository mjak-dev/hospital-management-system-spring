package com.example.session4practice.view;

import com.example.session4practice.controller.dao.DoctorDAO;
import com.example.session4practice.controller.dao.MedicineDAO;
import com.example.session4practice.controller.dao.PatientDAO;
import com.example.session4practice.model.entities.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class PatientView {

    public static void main(String[] args) {
        PatientDAO patientDAO = new PatientDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.adding new patient \n2.delete patient \n3.all patient \n4.update patient ");
        int optedItem = scanner.nextInt();

        switch (optedItem) {
            case 1:
                PatientEntity medicalOperation = getMedicine();
                patientDAO.addPatientOrUpdate(medicalOperation);

                System.out.println("Patient added successfully");
                break;
            case 2:
                System.out.println("enter Patient id: ");
                int id = scanner.nextInt();
                patientDAO.delete(id);

                System.out.println("Patient deleted successfully");
                break;
            case 3:
                int start = 0;
                int perPage = 2;
                long all = patientDAO.getPatientCount();
                while(start < all){
                    List<PatientEntity> doctors = patientDAO.getPatientPagination(start,perPage);
                    start+= perPage+1;

                    System.out.println(doctors);
                }
                break;
            case 4:
                PatientEntity patientEntity = getMedicine();
                long medicalOperationId = patientDAO.getPatientId(patientEntity);
                patientEntity.setId(medicalOperationId);
                patientDAO.addPatientOrUpdate(patientEntity);

                break;
            default:
                main(args);
        }



    }

    public static PatientEntity getMedicine() {
        DoctorDAO doctorDAO = new DoctorDAO();

        Scanner scanner = new Scanner(System.in);

        PersonalInfoEntity personalInfo = PersonalInfoView.getPersonalInfoFromConsole();

        System.out.println("enter date: ");
        System.out.print("year: ");
        int year = scanner.nextInt();
        System.out.print("month: ");
        int month = scanner.nextInt();
        System.out.print("day: ");
        int day = scanner.nextInt();

        List<MedicalOperationEntity> medicalOperations = new ArrayList<>();
        boolean wannaContinue = true;
        while(wannaContinue) {
            medicalOperations.add(MedicalOperationView.getMedicalOperation());

            System.out.println("do you wanna continue (y/n)");
            wannaContinue = (scanner.next()).equalsIgnoreCase("y");
        }

        SicknessTypeEntity sicknessType = SicknessTypeView.getSicknessType();

        List<DoctorEntity> doctors = doctorDAO.getAll();
        System.out.println(doctors);
        int index = 0;
        while(index >=0 && index < doctors.size()) {
            System.out.println("enter doctor number: ");
            index = scanner.nextInt();

            index--;
        }
        DoctorEntity doctor = doctors.get(index);

        List<MedicineEntity> medicines = new ArrayList<>();
        boolean hasNext = true;
        while(hasNext) {
            MedicineEntity medicineEntity = MedicineView.getMedicine();

            System.out.println("is next medicine (y/n)");
            hasNext = scanner.next().equalsIgnoreCase("y");

            medicines.add(medicineEntity);
        }

        PatientEntity patient = new PatientEntity(personalInfo,new Date(),medicalOperations,-1,sicknessType,doctor,medicines);
        patient.calculateCostPerNow();
        return patient;
    }

}
