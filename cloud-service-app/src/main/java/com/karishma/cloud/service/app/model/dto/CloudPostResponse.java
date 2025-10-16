package com.karishma.cloud.service.app.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CloudPostResponse {
    private  String vendorId;
    private String vendorAddress;
    private String vendorPhoneNumber;
    private String vendorName;

}
