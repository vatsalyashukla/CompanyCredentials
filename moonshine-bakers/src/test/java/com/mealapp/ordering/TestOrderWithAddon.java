package com.mealapp.ordering;

import com.mealapp.ordering.domain.addon.AddonType;
import com.mealapp.ordering.domain.meal.Meal;
import com.mealapp.ordering.domain.meal.MealCategory;
import com.mealapp.ordering.domain.order.Order;
import com.mealapp.ordering.domain.order.OrderService;
import com.mealapp.ordering.domain.pricing.Coupon;
import com.mealapp.ordering.domain.pricing.PricingStrategy;
import com.mealapp.ordering.domain.vendor.Vendor;
import com.mealapp.ordering.domain.vendor.VendorType;
import com.mealapp.ordering.factory.AddOnFactory;
import com.mealapp.ordering.factory.PricingStrategyFactory;
import com.mealapp.ordering.factory.VendorFactory;
import com.mealapp.ordering.implementation.pricing.DiscountedPricingStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestOrderWithAddon {


    public final Logger logger =
            LoggerFactory.getLogger(this.getClass());

    @BeforeTest

    public void beforeTest(){
        logger.info("The testing of the meal with only one addon has been started");
    }

    @Test(groups = {"smoke"})

    public void testOrderWithOneAddOn(){

        Vendor vendor = VendorFactory.createVendor(VendorType.KFC);

        Meal baseMeal = vendor.createMeal(MealCategory.DINNER);

        double basePrice = baseMeal.getPrice();

        Meal mealWithAddon = AddOnFactory.addAddon(baseMeal , AddonType.CHEESE);

        PricingStrategy pricingStrategy = PricingStrategyFactory.createStrategy(null);

        Order order = new Order(
                mealWithAddon,
                vendor,
                pricingStrategy,
                "extra cheese please"
        );

        OrderService orderService = new OrderService();

        double finalPrice = orderService.placeOrder(order);

        Assert.assertTrue(finalPrice>basePrice , "Final price must be greater after addon");

        Assert.assertTrue(mealWithAddon.getDescription().toLowerCase().contains("cheese"), "Meal Description should contain cheese");


    }


}
