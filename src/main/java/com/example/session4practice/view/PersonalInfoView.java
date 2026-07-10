package com.example.session4practice.view;

import com.example.session4practice.model.entities.PersonalInfoEntity;

import java.util.Date;
import java.util.Scanner;

public class PersonalInfoView {
    public static void main(String[] args) {


    }

    public static PersonalInfoEntity getPersonalInfoFromConsole() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter your first name and your last name: ");
        String name = scanner.nextLine();

        System.out.println("enter your age");
        int age = scanner.nextInt();

        System.out.println("enter your birthdate: ");
        System.out.print("day: ");
        int dayOfBirth = scanner.nextInt();
        System.out.print("month: ");
        int monthOfBirth = scanner.nextInt();
        System.out.print("Year: ");
        int yearOfBirth = scanner.nextInt();

        Date birthDate = new Date(yearOfBirth,monthOfBirth,dayOfBirth);

        return new PersonalInfoEntity(name,age,birthDate);
    }

}
