package com.example.session4practice.controller.utilitties;

import com.example.session4practice.controller.dao.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean
    public DoctorDAO getDoctorDAO() {
        return new DoctorDAO();
    }

    @Bean
    public MedicalOperationDAO getMedicalOperationDAO() {
        return new MedicalOperationDAO();
    }

    @Bean
    public MedicineDAO getMedicineDAO() {
        return new MedicineDAO();
    }

    @Bean
    public PatientDAO getPatientDAO() {
        return new PatientDAO();
    }

    @Bean
    public PersonalInfoDAO getPersonalInfoDAO() {
        return new PersonalInfoDAO();
    }

    @Bean
    SicknessTypeDAO getSicknessTypeDAO() {
        return new SicknessTypeDAO();
    }

}
