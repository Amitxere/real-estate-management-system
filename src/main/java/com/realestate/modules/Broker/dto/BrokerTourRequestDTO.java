package com.realestate.modules.Broker.dto;

import com.realestate.modules.tour.enums.TourStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrokerTourRequestDTO {

    private Long id;

    private Long buyerId;
    private String buyerName;
    private String buyerEmail;
    private String buyerPhone;

    private Long propertyId;
    private String propertyTitle;

    private Long brokerId;

    private LocalDate tourDate;
    private LocalTime tourTime;
    private String notes;
    private TourStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
