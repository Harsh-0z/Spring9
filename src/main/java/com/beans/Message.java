package com.beans;


import org.springframework.stereotype.Component;

@Component("message")
public class Message {

    public String returnMessage(String msg) {
        return msg;
    }
}
