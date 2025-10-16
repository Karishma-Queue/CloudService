package com.karishma.cloud.service.app.model.dto;

import com.karishma.cloud.service.app.model.CloudVendor;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CloudResponse {

   private String vendorName;
   private String vendorPhoneNumber;
   private String vendorAddress;

   public CloudResponse(CloudVendor cloudvendor)
   {
       this.vendorName= cloudvendor.getVendorName();
       this.vendorPhoneNumber=cloudvendor.getVendorPhoneNumber();
       this.vendorAddress=cloudvendor.getVendorAddress();

   }

}
