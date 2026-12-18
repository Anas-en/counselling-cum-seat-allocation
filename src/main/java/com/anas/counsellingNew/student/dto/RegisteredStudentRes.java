package com.anas.counsellingNew.student.dto;

import com.anas.counsellingNew.student.entity.Student;

public record RegisteredStudentRes(String name , String email , String registrationNo)
{
    public static RegisteredStudentRes from(Student student){
        return new RegisteredStudentRes(
                student.getName(),
                student.getEmail(),
                student.getRegistrationNo()
        );
    }
}
