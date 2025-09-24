package com.learning.HospitalManagement;

import com.learning.HospitalManagement.entity.Patient;
import com.learning.HospitalManagement.entity.type.BloodGroupType;
import com.learning.HospitalManagement.repository.PatientRepository;
import com.learning.HospitalManagement.service.PatientService;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods() {
        //Patient patient = patientService.getPatientById(1L);
        //Patient patient = patientRepository.findByName("Mohamed Khalid");

//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(
//                LocalDate.of(2000, 11, 26), "ambika@gmail.com"
//        );

        //List<Patient> patientList = patientRepository.findByNameContaining("B");

        //List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

        //List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(2000, 1, 1));

        //System.out.println(patientList);

        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(0,2, Sort.by("name")));
        for(Patient patient : patientList) {
            System.out.println(patient);
        }

//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(Object[] objects : bloodGroupList) {
//            System.out.println(objects[0] +" "+ objects[1]);
//        }

//        int rowsUpdated = patientRepository.updateNameWithId("Mohamed Khalid", 1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(BloodGroupResponseEntity bloodGroupResponse : bloodGroupList) {
//            System.out.println(bloodGroupResponse);
//        }
    }
}
