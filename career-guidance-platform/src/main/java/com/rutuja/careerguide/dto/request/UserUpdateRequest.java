package com.rutuja.careerguide.dto.request;

import com.rutuja.careerguide.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {

    private String fullName;

    private String email;

    private String password;

    private Role role;
}