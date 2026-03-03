package com.ga.unilever.rfidscanner.model;

import java.io.Serializable;

public class LoginBody implements Serializable {
    String email;
    String password;

    public LoginBody(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
