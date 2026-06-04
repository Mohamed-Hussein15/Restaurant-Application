package com.RestaurantApplication.RestaurantApplication.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BundleMessage<T>{

    private String messageEn;
    private String messageAr;
    private T data;

}
