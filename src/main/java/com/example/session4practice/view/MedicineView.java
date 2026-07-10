package com.example.session4practice.view;

import com.example.session4practice.controller.dao.MedicineDAO;
import com.example.session4practice.model.entities.MedicalOperationEntity;
import com.example.session4practice.model.entities.MedicineEntity;

import java.util.List;
import java.util.Scanner;

public class MedicineView {

    public static void main(String[] args) {
        MedicineDAO medicineDAO = new MedicineDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.adding new medicine \n2.delete medicine \n3.all medicine \n4.update medicine ");
        int optedItem = scanner.nextInt();

        switch (optedItem) {
            case 1:
                MedicineEntity medicalOperation = getMedicine();
                medicineDAO.addMedicine(medicalOperation);

                System.out.println("Medicine added successfully");
                break;
            case 2:
                System.out.println("enter Medicine id: ");
                int id = scanner.nextInt();
                medicineDAO.delete(id);

                System.out.println("Medical Operation deleted successfully");
                break;
            case 3:
                int start = 0;
                int perPage = 2;
                long all = medicineDAO.getMedicineCount();
                while(start < all){
                    List<MedicineEntity> doctors = medicineDAO.getMedicinePagination(start,perPage);
                    start+= perPage+1;

                    System.out.println(doctors);
                }
                break;
            case 4:
                MedicineEntity medicalOperation1 = getMedicine();
                long medicalOperationId = medicineDAO.getMedicalOperationId(medicalOperation1);
                medicalOperation1.setId(medicalOperationId);
                medicineDAO.updateMedicine(medicalOperation1);

                break;
            default:
                main(args);
        }



    }

    public static MedicineEntity getMedicine() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter Medicine Name: ");
        String name = scanner.nextLine();

        System.out.println("enter Medicine usage: ");
        String usage = scanner.next();

        System.out.println("Enter medicine cost: ");
        long cost = scanner.nextLong();

        return new MedicineEntity(name,usage,cost);

    }

}
