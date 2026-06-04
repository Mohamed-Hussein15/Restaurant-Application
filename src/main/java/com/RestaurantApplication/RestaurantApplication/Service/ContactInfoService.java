package com.RestaurantApplication.RestaurantApplication.Service;

import com.RestaurantApplication.RestaurantApplication.model.ContactInfo;
import org.springframework.stereotype.Service;

@Service
public interface ContactInfoService {
    ContactInfo save(ContactInfo contactInfo);
}
