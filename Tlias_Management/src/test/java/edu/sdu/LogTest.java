package edu.sdu;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class LogTest {
    private static final Logger log = LoggerFactory.getLogger(LogTest.class);

    @Test
    public void testLog() {
        log.debug("start");

        int sum;
        sum = 1 + 1;
        log.info("sum:" + sum);

        log.debug("end");
    }
}
