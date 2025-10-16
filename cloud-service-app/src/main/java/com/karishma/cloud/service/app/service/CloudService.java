package com.karishma.cloud.service.app.service;

import com.karishma.cloud.service.app.exception.IdNotFound;
import com.karishma.cloud.service.app.model.CloudVendor;
import com.karishma.cloud.service.app.model.dto.CloudPostResponse;
import com.karishma.cloud.service.app.model.dto.CloudResponse;
import com.karishma.cloud.service.app.model.dto.CloudServiceRequest;
import com.karishma.cloud.service.app.repository.CloudServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
    public class CloudService {


    private final CloudServiceRepository cloudServiceRepository;

    public CloudResponse getUser(String id) {
        Optional<CloudVendor> optionalCloudVendor = cloudServiceRepository.findByVendorId(id);
        if (optionalCloudVendor.isPresent()) {
            CloudVendor cloudVendor = optionalCloudVendor.get();
            return new CloudResponse(cloudVendor);
        } else {
            throw new IdNotFound("Id does not exist");
        }

    }
    public CloudPostResponse createCloud(CloudServiceRequest request)
    {
        CloudVendor vendor = CloudVendor.builder()
                .vendorName(request.getVendorName())
                .vendorPhoneNumber(request.getVendorPhoneNumber())
                .vendorAddress(request.getVendorAddress())
                .build();
        cloudServiceRepository.save(vendor);
        return new CloudPostResponse(
                vendor.getVendorId(),
                vendor.getVendorAddress(),
                vendor.getVendorPhoneNumber(),
                vendor.getVendorName()
        );



    }
    public List<CloudVendor> getAllVendors() {
        return cloudServiceRepository.findAll();
    }
    public CloudResponse updateVendor(String id,CloudServiceRequest request)
    {
        Optional<CloudVendor> optionalVendor=cloudServiceRepository.findByVendorId(id);
        if(optionalVendor.isPresent())
        {
            CloudVendor vendor = optionalVendor.get();
            vendor.setVendorAddress(request.getVendorAddress());
            vendor.setVendorName(request.getVendorName());
            vendor.setVendorPhoneNumber(request.getVendorPhoneNumber());
            cloudServiceRepository.save(vendor);
          return new CloudResponse(vendor);

        }
        else {
            throw new IdNotFound("Id does not exist");
        }
    }
    public ResponseEntity<String> deleteVendor(String id) {
        Optional<CloudVendor> optionalVendor = cloudServiceRepository.findByVendorId(id);
        if(optionalVendor.isPresent()) {
            cloudServiceRepository.delete(optionalVendor.get());
            return ResponseEntity.ok("Vendor deleted successfully");

        } else {
            throw new IdNotFound("Vendor with id " + id + " not found");
        }
    }




}
