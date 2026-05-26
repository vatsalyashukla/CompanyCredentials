package com.mealapp.ordering.factory;

import com.mealapp.ordering.domain.vendor.Vendor;
import com.mealapp.ordering.domain.vendor.VendorType;
import com.mealapp.ordering.implementation.vendor.BlueToKaiVendor;
import com.mealapp.ordering.implementation.vendor.KfcVendor;
import com.mealapp.ordering.implementation.vendor.StarbucksVendor;
import com.mealapp.ordering.implementation.vendor.ThirdWaveCoffeeVendor;

public class VendorFactory {

    private VendorFactory() {}

    public static Vendor createVendor(VendorType type) {
        return switch (type) {
            case KFC -> new KfcVendor();
            case STARBUCKS -> new StarbucksVendor();
            case THIRD_WAVE_COFFEE -> new ThirdWaveCoffeeVendor();
            case BLUE_TOKAI -> new BlueToKaiVendor();
            default -> throw new IllegalArgumentException("Unsupported vendor: " + type);
        };
    }
}
