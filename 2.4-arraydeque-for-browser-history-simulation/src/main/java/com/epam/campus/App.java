package com.epam.campus;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        BrowserHistory browser = new BrowserHistory("google.com");

        browser.visit("facebook.com");
        browser.visit("youtube.com");

        System.out.println(browser.back());
        System.out.println(browser.back());
        System.out.println(browser.forward());

        browser.visit("linkedin.com");

        System.out.println(browser.forward());
        System.out.println(browser.back());
    }

    }

