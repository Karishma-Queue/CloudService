package com.karishma.cloud.service.app.controller;


import com.karishma.cloud.service.app.model.CloudVendor;
import com.karishma.cloud.service.app.model.dto.CloudPostResponse;
import com.karishma.cloud.service.app.model.dto.CloudResponse;
import com.karishma.cloud.service.app.model.dto.CloudServiceRequest;
import com.karishma.cloud.service.app.service.CloudService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cloud")
public class CloudVendorServiceApi {
 private final CloudService cloudservice;
    @GetMapping("/{id}")
    public CloudResponse getUserById(@PathVariable String id)
    {

       return cloudservice.getUser(id);

    }

   @GetMapping("/all")
   public List<CloudVendor> getAllVendorResponses() {
       return cloudservice.getAllVendors();
   }

    @PostMapping("/post")
    public CloudPostResponse createUser(@RequestBody CloudServiceRequest request) {
        return cloudservice.createCloud(request);
    }
    @PutMapping("/{id}")
    public CloudResponse updateVendor(@PathVariable String id,@RequestBody CloudServiceRequest request)
    {
        return cloudservice.updateVendor(id,request);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteVendor(@PathVariable String id)
    {
        return cloudservice.deleteVendor(id);
    }

}
