package com.ytdev.pulsar_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.pulsar.annotation.EnablePulsar;

@EnablePulsar
@SpringBootApplication
public class PulsarDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulsarDemoApplication.class, args);
    }

}
