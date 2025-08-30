package com.ir.model.user.dto.request;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserUpdateRequest {


    private String firstName;

    private String lastName;

    private String phoneNumber;

}
