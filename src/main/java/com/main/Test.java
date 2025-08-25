package com.main;

import com.beans.WishMessageGenerator;
import com.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        try(AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)){


            WishMessageGenerator wmg = context.getBean(WishMessageGenerator.class);
            WishMessageGenerator wmg2 = context.getBean(WishMessageGenerator.class);

            System.out.println(wmg==wmg2);

            System.out.println(wmg.hashCode()+"---------"+wmg2.hashCode());


            wmg.wishMsg("hello how are you");

            LocalDate ld1 = context.getBean("ld",LocalDate.class);
            LocalDate ld2 = context.getBean("ld",LocalDate.class);

            System.out.println(ld1==ld2);

            System.out.println(ld1.equals(ld2));


            System.out.println(ld1.hashCode()+"---------"+ld2.hashCode());


            System.out.println(ld1.getDayOfMonth());



        }
    }

}
