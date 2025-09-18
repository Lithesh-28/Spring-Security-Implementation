package com.litheshShetty.springSecurityDemo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Users {

    @Id
    private int id;

    @Column(name="username",length = 100)
    private String userName;

    @Column(name="password",length = 100)
    private String password;

}
