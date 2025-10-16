package com.karishma.cloud.service.app.repository;
import com.karishma.cloud.service.app.model.CloudVendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface  CloudServiceRepository extends JpaRepository<CloudVendor,String> {
    Optional<CloudVendor> findByVendorId(String vendorId);

}
