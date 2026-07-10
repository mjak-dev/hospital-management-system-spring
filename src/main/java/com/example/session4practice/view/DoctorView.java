package com.example.session4practice.view;

import com.example.session4practice.controller.dao.DoctorDAO;
import com.example.session4practice.model.entities.DoctorEntity;
import com.example.session4practice.model.entities.PersonalInfoEntity;
import org.eclipse.osgi.container.SystemModule;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DoctorView {
    public static void main(String[] args) {
        DoctorDAO doctorDAO = new DoctorDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1.adding new doctor\n2.delete doctor\n3.all doctors\n4.update doctor");
        int optedItem = scanner.nextInt();

        switch (optedItem) {
            case 1:
                PersonalInfoEntity personalInfo = PersonalInfoView.getPersonalInfoFromConsole();
                doctorDAO.addDoctor(new DoctorEntity(personalInfo));

                System.out.println("Doctor added successfully");
                break;
            case 2:
                System.out.println("enter doctor id: ");
                int id = scanner.nextInt();
                doctorDAO.deleteDoctor(id);

                System.out.println("doctor deleted successfully");
                break;
            case 3:
                int start = 0;
                int perPage = 2;
                long all = doctorDAO.getDoctorCount();
                while(start < all){
                    List<DoctorEntity> doctors = doctorDAO.getDoctorPagination(start,perPage);
                    start+= perPage+1;

                    System.out.println(doctors);
                }
                break;
            case 4:
                PersonalInfoEntity updatePersonalInfo = PersonalInfoView.getPersonalInfoFromConsole();
                DoctorEntity doctor = doctorDAO.getDoctor(updatePersonalInfo);
                doctorDAO.updateDoctor(doctor);
                break;
            default:
                main(args);
        }



    }
}
