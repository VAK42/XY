package com.vak.xClone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
@SpringBootApplication
@EnableCaching
public class XCloneApplication {
  public static void main(String[] args) {
    SpringApplication.run(XCloneApplication.class, args);
  }
}