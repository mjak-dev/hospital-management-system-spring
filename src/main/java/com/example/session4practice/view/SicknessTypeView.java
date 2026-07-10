package com.example.session4practice.view;

import com.example.session4practice.controller.dao.SicknessTypeDAO;
import com.example.session4practice.model.entities.MedicineEntity;
import com.example.session4practice.model.entities.SicknessTypeEntity;

import java.util.List;
import java.util.Scanner;

public class SicknessTypeView {

    public static void main(String[] args) {
        SicknessTypeDAO sicknessTypeDAO = new SicknessTypeDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.adding new sickness type \n2.delete sickness type \n3.all sickness type \n4.update sickness type ");
        int optedItem = scanner.nextInt();

        switch (optedItem) {
            case 1:
                SicknessTypeEntity sicknessType = getSicknessType();
                sicknessTypeDAO.addSicknessType(sicknessType);

                System.out.println("sickness type added successfully");
                break;
            case 2:
                System.out.println("enter sickness type id: ");
                int id = scanner.nextInt();
                sicknessTypeDAO.deleteSicknessType(id);

                System.out.println("SicknessType deleted successfully");
                break;
            case 3:
                int start = 0;
                int perPage = 2;
                long all = sicknessTypeDAO.getSicknessTypeCount();
                while(start < all){
                    List<SicknessTypeEntity> doctors = sicknessTypeDAO.getSicknessTypePagination(start,perPage);
                    start+= perPage+1;

                    System.out.println(doctors);
                }
                break;
            case 4:
                SicknessTypeEntity medicalOperation1 = getSicknessType();
                long medicalOperationId = sicknessTypeDAO.getSicknessTypeId(medicalOperation1);
                medicalOperation1.setId(medicalOperationId);
                sicknessTypeDAO.updateSicknessType(medicalOperation1);

                break;
            default:
                main(args);
        }



    }

    public static SicknessTypeEntity getSicknessType() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter sickness type Name: ");
        String name = scanner.nextLine();

        System.out.println("enter sickness type description: ");
        String description = scanner.next();

        return new SicknessTypeEntity(name,description);

    }

}
