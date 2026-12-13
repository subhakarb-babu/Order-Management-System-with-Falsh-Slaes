package com.flashsale.oms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point. Phase 1 runs every module (auth, inventory, ordering, payment)
 * in one process. Each module lives in its own package so it can be split
 * into a separate service in Phase 4.
 */
@SpringBootApplication
public class OmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(OmsApplication.class, args);
    }
}
