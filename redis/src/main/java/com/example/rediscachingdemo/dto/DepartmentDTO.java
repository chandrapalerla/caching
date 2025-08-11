package com.example.rediscachingdemo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDTO implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
}
