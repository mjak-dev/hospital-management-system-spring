package com.example.session4practice.view;

import com.example.session4practice.controller.dao.MedicalOperationDAO;
import com.example.session4practice.model.entities.MedicalOperationEntity;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MedicalOperationView {
    public static void main(String[] args) {
        MedicalOperationDAO medicalOperationDAO = new MedicalOperationDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.adding new medical operation \n2.delete medical operation \n3.all medical operations \n4.update medical operation ");
        int optedItem = scanner.nextInt();

        switch (optedItem) {
            case 1:
                MedicalOperationEntity medicalOperation = getMedicalOperation();
                medicalOperationDAO.addMedicalOperation(medicalOperation);

                System.out.println("medical operation added successfully");
                break;
            case 2:
                System.out.println("enter medical operation id: ");
                int id = scanner.nextInt();
                medicalOperationDAO.delete(id);

                System.out.println("Medical Operation deleted successfully");
                break;
            case 3:
                int start = 0;
                int perPage = 2;
                long all = medicalOperationDAO.getMedicalOperationsCount();
                while(start < all){
                    List<MedicalOperationEntity> doctors = medicalOperationDAO.getDoctorPagination(start,perPage);
                    start+= perPage+1;

                    System.out.println(doctors);
                }
                break;
            case 4:
                MedicalOperationEntity medicalOperation1 = getMedicalOperation();
                long medicalOperationId = medicalOperationDAO.getMedicalOperationId(medicalOperation1);
                medicalOperation1.setId(medicalOperationId);
                medicalOperationDAO.updateMedicalOperation(medicalOperation1);

                break;
            default:
                main(args);
        }



    }

    public static MedicalOperationEntity getMedicalOperation() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter name of medical operation : ");
        String name = scanner.nextLine();

        System.out.println("enter description of medical operation : ");
        String description = scanner.nextLine();

        System.out.println("enter sickness type of patient  : ");
        String sicknessType = scanner.nextLine();

        System.out.println("enter date of visit: ");
        System.out.print("year: ");
        int year = scanner.nextInt();
        System.out.print("month: ");
        int month = scanner.nextInt();
        System.out.print("day: ");
        int day = scanner.nextInt();

        Date date = new Date(year,month,day);

        System.out.println("enter cost of "+name+": ");
        long cost = scanner.nextLong();

        return new MedicalOperationEntity(name,name,sicknessType,date,cost);

    }

}
