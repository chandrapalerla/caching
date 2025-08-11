package com.example.rediscachingdemo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationDTO implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String city;
    private String state;
    private String country;
}
