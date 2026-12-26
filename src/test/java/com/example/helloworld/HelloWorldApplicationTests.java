package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class HelloWorldApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoads() {
    }

    @Test
    void helloControllerIsARestControllerBean() {
        assertThat(applicationContext.containsBean("helloController")).isTrue();
        assertThat(applicationContext.getBean("helloController").getClass())
                .hasAnnotation(org.springframework.web.bind.annotation.RestController.class);
    }
}