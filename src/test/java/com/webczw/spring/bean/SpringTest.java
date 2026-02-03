package com.webczw.spring.bean;

import com.webczw.spring.core.ApplicationContext;
import com.webczw.spring.core.ClassPathXmlApplicationContext;
import org.junit.Test;

public class SpringTest {
    @Test
    public void testMySpring(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("demo-spring.xml");
        User user = applicationContext.getBean(User.class);
        System.out.println(user);
    }
}
