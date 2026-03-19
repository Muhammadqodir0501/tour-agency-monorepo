package com.example.notificationservice.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@ToString
public class TourCreatedEvent implements Serializable {
    private String tourTitle;
    private String city;
    private Double price;
    private LocalDate startDate;
    private String authorEmail;
}
