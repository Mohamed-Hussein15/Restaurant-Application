package com.RestaurantApplication.RestaurantApplication.Service.impl;

import com.RestaurantApplication.RestaurantApplication.Service.ContactInfoService;
import com.RestaurantApplication.RestaurantApplication.exceptions.EmptyValueException;
import com.RestaurantApplication.RestaurantApplication.model.ContactInfo;
import com.RestaurantApplication.RestaurantApplication.repository.ContactInfoRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {
    private final ContactInfoRepository contactInfoRepository;

    public ContactInfoServiceImpl(ContactInfoRepository contactInfoRepository) {
        this.contactInfoRepository = contactInfoRepository;
    }

    @Override
    public ContactInfo save(ContactInfo contactInfo) {

        if (contactInfo.getName() == null || contactInfo.getName().isBlank()) {
            throw new EmptyValueException("Name must not be empty");
        }

        if (contactInfo.getEmail() == null || contactInfo.getEmail().isBlank()) {
            throw new EmptyValueException("Email must not be empty");
        }

        return contactInfoRepository.save(contactInfo);
    }
}
