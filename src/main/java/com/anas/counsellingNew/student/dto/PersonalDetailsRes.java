package com.anas.counsellingNew.student.dto;

import com.anas.counsellingNew.common.enums.Gender;
import com.anas.counsellingNew.common.enums.SocialCategory;
import com.anas.counsellingNew.student.entity.Student;

import java.time.LocalDate;

public record PersonalDetailsRes(String fatherName ,
                                 String motherName ,
                                 LocalDate dob ,
                                 Gender gender ,
                                 Long jeeAppNo ,
                                 SocialCategory claimedCategory) {
    public static PersonalDetailsRes from(Student student){
        return new PersonalDetailsRes(student.getFatherName(),
                student.getMotherName(),
                student.getDob(),
                student.getGender(),
                student.getJeeAppNo(),
                student.getClaimedCategory());
    }

}
