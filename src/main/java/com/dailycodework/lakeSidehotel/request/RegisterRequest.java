package com.dailycodework.lakesidehotel.request;

import lombok.Data;

@Data
public class RegisterRequest {
    private String firstName;
    private String lastName;
    private String role;
    private String email;
    private String password;
}
