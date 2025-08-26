package net.javaguides.springboot_rabbitmq.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class User   {
    private int id;
    private String firstName;
    private String lastName;
}
