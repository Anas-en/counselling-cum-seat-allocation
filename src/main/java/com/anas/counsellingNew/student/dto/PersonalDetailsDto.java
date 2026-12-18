package com.anas.counsellingNew.student.dto;

import com.anas.counsellingNew.common.enums.Gender;
import com.anas.counsellingNew.common.enums.SocialCategory;
import com.anas.counsellingNew.student.entity.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record PersonalDetailsDto(  @NotBlank(message = "Father name is required")
                                   String fatherName,

                                   @NotBlank(message = "Mother name is required")
                                   String motherName,

                                   @NotNull(message = "Date of birth is required")
                                   @Past(message = "Date of birth must be in the past")
                                   LocalDate dob,

                                   @NotNull(message = "Gender is required")
                                   Gender gender,

                                   @NotNull(message = "JEE application number is required")
                                   @Positive(message = "JEE application number must be positive")
                                   Long jeeAppNo,

                                   @NotNull(message = "Social category is required")
                                   SocialCategory claimedCategory
)
{
public static Student updateStudent(Student student , PersonalDetailsDto dto){
    student.setFatherName(dto.fatherName());
    student.setMotherName(dto.motherName());
    student.setDob(dto.dob());
    student.setGender(dto.gender());
    student.setJeeAppNo(dto.jeeAppNo());
    student.setClaimedCategory(dto.claimedCategory());

    return student;
}
}

