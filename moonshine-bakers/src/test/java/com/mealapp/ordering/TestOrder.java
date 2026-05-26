package com.mealapp.ordering;

import com.mealapp.ordering.domain.meal.Meal;
import com.mealapp.ordering.domain.meal.MealCategory;
import com.mealapp.ordering.domain.order.Order;
import com.mealapp.ordering.domain.order.OrderService;
import com.mealapp.ordering.domain.pricing.PricingStrategy;
import com.mealapp.ordering.domain.vendor.Vendor;
import com.mealapp.ordering.domain.vendor.VendorType;
import com.mealapp.ordering.factory.PricingStrategyFactory;
import com.mealapp.ordering.factory.VendorFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class TestOrder {
   public final Logger logger =
            LoggerFactory.getLogger(this.getClass());

    @Test(groups = {"smoke"})
    @Parameters({"vendorName", "mealCategory"})
    public void placeOrderSmokeTest(
            @Optional("KFC") String vendorName,
            @Optional("LUNCH") String mealCategory) {

        VendorType vendorType = VendorType.valueOf(vendorName.toUpperCase());
        MealCategory category = MealCategory.valueOf(mealCategory.toUpperCase());


        Vendor vendor = VendorFactory.createVendor(vendorType);

        Meal meal = vendor.createMeal(category);

        PricingStrategy pricingStrategy =
                PricingStrategyFactory.createStrategy(null);

        Order order = new Order(
                meal,
                vendor,
                pricingStrategy,
                "no onions"
        );

        OrderService orderService = new OrderService();
        double finalPrice = orderService.placeOrder(order);


        Assert.assertTrue(finalPrice > 0,
                "Final price should be greater than zero");
        logger.info(vendorName);
        logger.info(mealCategory);

//        System.out.println(vendorName);
//        System.out.println(mealCategory);
    }


}
