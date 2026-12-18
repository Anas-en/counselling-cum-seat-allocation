package com.anas.counsellingNew.student.mapper;


import com.anas.counsellingNew.student.dto.PersonalDetailsDto;
import com.anas.counsellingNew.student.dto.RegisteredStudentRes;
import com.anas.counsellingNew.student.entity.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

public class StudentMapper {

    public void updateStudentPersonal(PersonalDetailsDto dto, Student student){
        student.setFatherName(dto.fatherName());
        student.setMotherName(dto.motherName());
        student.setDob(dto.dob());
        student.setGender(dto.gender());
        student.setJeeAppNo(dto.jeeAppNo());
        student.setClaimedCategory(dto.claimedCategory());
    }
}
