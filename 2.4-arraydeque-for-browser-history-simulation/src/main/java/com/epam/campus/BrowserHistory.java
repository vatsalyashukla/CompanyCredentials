package com.epam.campus;

import java.util.ArrayDeque;

public class BrowserHistory {

    private ArrayDeque<String> backStack = new ArrayDeque<>();
    private ArrayDeque<String> forwardStack = new ArrayDeque<>();
    private String currentPage;

    public BrowserHistory(String homepage) {
        this.currentPage = homepage;
    }


    public void visit(String url) {
        backStack.push(currentPage);
        currentPage = url;
        forwardStack.clear(); // clear forward history
    }


    public String back() {
        if (!backStack.isEmpty()) {
            forwardStack.push(currentPage);
            currentPage = backStack.pop();
        }
        return currentPage;
    }


    public String forward() {
        if (!forwardStack.isEmpty()) {
            backStack.push(currentPage);
            currentPage = forwardStack.pop();
        }
        return currentPage;
    }

    public String getCurrentPage() {
        return currentPage;
    }
}