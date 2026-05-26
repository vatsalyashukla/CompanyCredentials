# Moonshine Bakers - Meal Ordering System

A simple console app that shows how we used design patterns in a real meal-ordering flow.

---[]([<details><s[<details><summa](url)ry>Click to expand</summary>
ummary>Click to
</details> expand</summary>
url
</details>](url))

## Table of Contents

1. [Project Overview](#project-overview)
2. [User Flow](#user-flow)
3. [Architecture & Design Patterns](#architecture--design-patterns)
   - [Factory Pattern](#factory-pattern)
   - [Decorator Pattern](#decorator-pattern)
   - [Strategy Pattern](#strategy-pattern)
4. [Project Structure](#project-structure)
5. [Design Pattern Implementation](#design-pattern-implementation)

---

## Project Overview
What you can do:
- Pick a vendor (KFC or Starbucks)
- Customize meals by stacking add-ons
- Apply discounts with coupons
- Switch themes for fun

---

## User Flow


[User Flow](https://epam-my.sharepoint.com/:i:/r/personal/anto_jonitha_epam_com/Documents/user%20flow.png?csf=1&web=1&e=ToBVSn)
---

## Architecture & Design Patterns

### **1. FACTORY PATTERN**

So imagine this: you're sitting in the app and you choose a vendor. The app needs to decide whether to create a KFC vendor or a Starbucks vendor. Without the factory pattern, you'd have a bunch of if-else statements scattered all over. With it? Clean. One place. Done.

#### Why We Actually Used It
- **No Vendor Coupling** - Your UI doesn't care if it's KFC or Starbucks
- **Easy to Add More** - Want to add Dominos? Just add a case, not rewrite everything
- **Single Source of Truth** - All vendor creation happens in one factory

#### The Factories We Built

**VendorFactory** - The main one
```java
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
```
Gives it a type, get back a vendor. That's it.

**MealFactory** - Creates burgers, pizzas, sandwiches based on what category you want

**AddOnFactory** - Generates decorators on the fly

**PricingStrategyFactory** - Decides if you get a normal or discounted price

#### How It Looks in Real Code

Without factory:
```java
Vendor vendor;
if (vendorType == VendorType.KFC) {
    vendor = new KfcVendor();
} else {
    vendor = new StarbucksVendor();
}
// scattered everywhere...
```

With factory:
```java
Vendor vendor = VendorFactory.createVendor(vendorType);
// clean, one line
```

---

### **2. DECORATOR PATTERN**

Here's the problem: You have a burger. Now someone wants it with cheese. Then someone else wants cheese AND veggies. Then cheese + veggies + spice. If you tried to create a class for every combination, you'd go insane.

Decorator pattern solves this beautifully. You wrap objects around each other. Each wrapper adds something. Stack as many as you want.

#### Why We Picked It
- **No Class Explosion** - Instead of 50 burger variants, you have 1 burger + add-ons
- **Mix and Match** - Combine add-ons however you want
- **Each Add-on is Independent** - Cheese doesn't care about spice, they're separate concerns

#### How It Works

**The Abstract Base**
```java
public abstract class AddonDecorator implements Meal {
    protected final Meal meal;  // wraps another meal
    
    protected AddonDecorator(Meal meal) {
        this.meal = meal;
    }
}
```

Key idea: It's a Meal wrapping another Meal. Like Russian nesting dolls.

**The Actual Add-ons**

- **CheeseDecorator** - Adds ₹50, adds "with extra cheese" to description
- **VeggiesDecorator** - Adds veggies topping
- **SpiceDecorator** - Makes it spicy

#### Real Code Example

```java
Meal burger = new Burger();  // ₹1500
burger = new CheeseDecorator(burger);
burger = new VeggiesDecorator(burger);
burger = new SpiceDecorator(burger);

System.out.println(burger.getPrice());
System.out.println(burger.getDescription());
```

---

### **3. STRATEGY PATTERN**

Let's say you're calculating the final price. Sometimes it's full price, sometimes there's a discount. You could write it like:

```java
if (hasCoupon) {
    // apply discount
} else {
    // normal price
}
```

But that gets messy fast. Add loyalty programs? Add seasonal deals? Your if-else becomes a nightmare.

Strategy pattern says: "Let's make pricing a pluggable thing." Pick a strategy (normal or discounted), and the order uses it. Done.

#### Why We Used It
- **Swap Algorithms at Runtime** - Change pricing strategy without recompiling
- **Keep It Isolated** - Pricing logic stays in one place, doesn't leak everywhere
- **Easy to Test** - Test each strategy independently
- **Future-Proof** - Want to add loyalty? Just create a new strategy

#### The Strategies

**PricingStrategy Interface**
```java
public interface PricingStrategy {
    double calculatePrice(Meal meal);
}
```

That's it. One method. Every strategy implements it their own way.

**NormalPricingStrategy** - The boring one
```java
public double calculatePrice(Meal meal) {
    return meal.getPrice();  // just return it as-is
}
```

**DiscountedPricingStrategy** - The fun one
```java
public double calculatePrice(Meal meal) {
    if (!coupon.isActive())
        throw new IllegalArgumentException("coupon is not active");
    
    double originalPrice = meal.getPrice();
    double discountPercentage = coupon.getDiscountPercentage();
    double discountAmount = (originalPrice * discountPercentage) / 100;
    
    return originalPrice - discountAmount;
}
```

Check if coupon is valid, calculate discount, apply it. Clean.

#### Using Strategies

```java
Meal burger = new Burger();  // ₹1500

// Strategy 1: No discount
PricingStrategy normalPrice = new NormalPricingStrategy();
double price1 = normalPrice.calculatePrice(burger);
// Result: ₹1500

// Strategy 2: With coupon
Coupon coupon = new Coupon(20, true);  // 20% off
PricingStrategy discountPrice = new DiscountedPricingStrategy(coupon);
double price2 = discountPrice.calculatePrice(burger);
// Result: ₹1200 (20% off)

// Switch strategy whenever you want
PricingStrategy activeStrategy = hasCoupon ? discountPrice : normalPrice;
double finalPrice = activeStrategy.calculatePrice(burger);
```

---

## Project Structure

```
src/main/java/com/mealapp/ordering/
│
├── app/
│   ├── Application.java           (Entry point)
│   └── MealOrderingConsole.java    (Main console UI)
│
├── domain/                          (Core interfaces & abstractions)
│   ├── addon/
│   │   ├── AddonDecorator.java     (Abstract decorator)
│   │   └── AddonType.java
│   ├── meal/
│   │   ├── Meal.java               (Core interface)
│   │   ├── MealCategory.java
│   │   ├── MealSize.java
│   │   └── MealType.java
│   ├── order/
│   │   ├── Order.java              (Order entity)
│   │   └── OrderService.java       (Order processing)
│   ├── pricing/
│   │   ├── Coupon.java
│   │   └── PricingStrategy.java    (Strategy interface)
│   ├── theme/
│   │   ├── Theme.java
│   │   ├── ThemeManager.java
│   │   └── ThemeType.java
│   └── vendor/
│       ├── Vendor.java
│       └── VendorType.java
│
├── factory/                         (Factory pattern implementations)
│   ├── AddOnFactory.java
│   ├── MealFactory.java
│   ├── PricingStrategyFactory.java
│   └── VendorFactory.java
│
└── implementation/                  (Concrete implementations)
    ├── addon/
    │   ├── CheeseDecorator.java
    │   ├── SpiceDecorator.java
    │   └── VeggiesDecorator.java
    ├── meal/
    │   ├── Burger.java
    │   ├── Pizza.java
    │   └── Sandwich.java
    ├── pricing/
    │   ├── DiscountedPricingStrategy.java
    │   └── NormalPricingStrategy.java
    └── vendor/
        ├── KfcVendor.java
        └── StarbucksVendor.java
```

---

## Design Pattern Implementation

### **Factory Pattern Diagram**

https://epam-my.sharepoint.com/:i:/r/personal/anto_jonitha_epam_com/Documents/factory.png?csf=1&web=1&e=nlKhjF

---

### **Decorator Pattern Diagram**

https://epam-my.sharepoint.com/:i:/r/personal/anto_jonitha_epam_com/Documents/Decorator.png?csf=1&web=1&e=MOfbbH

---

### **Strategy Pattern Diagram**

https://epam-my.sharepoint.com/:i:/r/personal/anto_jonitha_epam_com/Documents/Stratergy.png?csf=1&web=1&e=T2fEly

## How to Run

```bash
# Build the project
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.mealapp.ordering.app.Application"

# Or compile and run directly
mvn clean package
java -cp target/MealApp-1.0-SNAPSHOT.jar com.mealapp.ordering.app.Application
```

---

## Key Takeaways

**The Big Picture:**

1. **Factory Pattern** keeps your code from knowing too much. Let it create objects without caring about implementation details.

2. **Decorator Pattern** solves the "explosion of subclasses" problem elegantly. Wrap instead of inherit.

3. **Strategy Pattern** lets you change behavior without touching the order code. Plug and play pricing.

4. **Patterns Aren't Magic** - They're solutions to common problems. Use them when they fit, not just for the sake of it.

5. **Composition > Inheritance** - Decorators wrap objects. Factories create objects. Both use composition over inheritance. It's more flexible.

---
