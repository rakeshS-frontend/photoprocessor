package com.myplantdiary.postprocessor.photoprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class PhotoprocessorApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhotoprocessorApplication.class, args);
    }

}
