package com.karishma.cloud.service.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CloudVendor {
    @Id
    @Builder.Default
    private String vendorId = UUID.randomUUID().toString();

    private String vendorName;
    private String vendorAddress;
    private String vendorPhoneNumber;
}
