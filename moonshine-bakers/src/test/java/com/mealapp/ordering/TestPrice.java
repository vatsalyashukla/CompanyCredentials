package com.mealapp.ordering;

import com.mealapp.ordering.domain.meal.Meal;
import com.mealapp.ordering.domain.meal.MealCategory;
import com.mealapp.ordering.domain.pricing.Coupon;
import com.mealapp.ordering.domain.vendor.Vendor;
import com.mealapp.ordering.domain.vendor.VendorType;
import com.mealapp.ordering.factory.VendorFactory;
import com.mealapp.ordering.implementation.pricing.DiscountedPricingStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestPrice {

    public final Logger logger =
            LoggerFactory.getLogger(this.getClass());

    @BeforeTest

    public void beforeTest(){
        logger.info("The testing of the price has been started");
    }

    @Test(groups = {"smoke"})
    public void shouldApplyDiscountWhenCouponIsActive() {

        Coupon coupon = new Coupon("1234", 30, true);
        DiscountedPricingStrategy pricingStrategy =
                new DiscountedPricingStrategy(coupon);

        Vendor vendor = VendorFactory.createVendor(VendorType.KFC);
        Meal meal = vendor.createMeal(MealCategory.DINNER);

        double actualPrice = pricingStrategy.calculatePrice(meal);

        double basePrice = meal.getPrice();
        double expectedPrice =
                basePrice - (basePrice * coupon.getDiscountPercentage()) / 100;

        Assert.assertEquals(
                actualPrice,
                expectedPrice,
                "Discounted price calculation is incorrect"
        );
    }



}
