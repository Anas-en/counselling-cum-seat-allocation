package com.anas.counsellingNew.student.dto;

import com.anas.counsellingNew.student.entity.Student;
import jakarta.validation.constraints.NotBlank;

public record RegisteredStudentRes(
        @NotBlank(message = "Name is required")
        String name ,

        @NotBlank(message = "Email is required")
        String email ,

        @NotBlank(message = "Regsitration No. must required")
        String registrationNo)
{
    public static RegisteredStudentRes from(Student student){
        return new RegisteredStudentRes(
                student.getName(),
                student.getEmail(),
                student.getRegistrationNo()
        );
    }
}
