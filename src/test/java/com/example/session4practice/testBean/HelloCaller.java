package com.example.session4practice.testBean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HelloCaller {

    @Autowired
    private PrintHello printHello;

    public void callMethod() {
        printHello.printHello();
    }
}
