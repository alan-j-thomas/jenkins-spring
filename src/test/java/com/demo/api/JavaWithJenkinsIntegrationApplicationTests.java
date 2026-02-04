package com.demo.api;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class JavaWithJenkinsIntegrationApplicationTests {

    public static Logger logger = LoggerFactory.getLogger(JavaWithJenkinsIntegrationApplicationTests.class);
    @Test
     void contextLoads() {
        logger.info("Testcase executing..");
        logger.info("Testcase executing second..");
        assertEquals(true, true);
    }

}
