package com.example.usermanagement.dto;

import com.example.usermanagement.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Data Transfer Object for User responses.
 * Includes calculated age in days.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;
    private String phoneNumber;

    /**
     * Age in days from birth date to current date
     */
    private Long ageInDays;

    /**
     * Converts User entity to UserDTO with calculated age in days.
     */
    public static UserDTO fromEntity(User user) {
        long ageInDays = ChronoUnit.DAYS.between(user.getDateOfBirth(), LocalDate.now());

        return UserDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .dateOfBirth(user.getDateOfBirth())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .ageInDays(ageInDays)
                .build();
    }
}
