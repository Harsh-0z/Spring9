package com.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("wmg")
@Scope("singleton")
public class WishMessageGenerator {
    @Autowired
    private Message msg;

    public void wishMsg(String message){
        String rtmsg = msg.returnMessage(message);
        System.out.println(rtmsg);
    }




}
