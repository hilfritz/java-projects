package com.rtz.rbmq.dto;

import lombok.Data;

@Data   //lombok - auto generate getter/setter/tostring/etc methods
public class User {
    private int id;
    private String firstName;
    private String lastName;
}
