package com.anas.counsellingNew.student.entity;


import com.anas.counsellingNew.auth.entity.User;
import com.anas.counsellingNew.common.enums.Gender;
import com.anas.counsellingNew.common.enums.SocialCategory;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor @Builder
@Entity
@Table(name = "students_profile", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_student_jee_app_no",
                columnNames = "jee_app_no"
        )
})
public class Student extends User {

    @Column(name = "registration_no",unique = true)
    private String registrationNo;


    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "mother_name")
    private String motherName;

    @Column(name = "dob")
    private LocalDate dob;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "jee_app_no")
    private Long jeeAppNo;

    @Enumerated(EnumType.STRING)
    private SocialCategory claimedCategory;

    @Enumerated(EnumType.STRING)
    private SocialCategory verifiedCategory;
}
