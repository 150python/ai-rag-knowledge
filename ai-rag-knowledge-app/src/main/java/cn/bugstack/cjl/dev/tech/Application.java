package cn.bugstack.cjl.dev.tech;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author Administrator
 * @description
 * @create 2026/11/29 16:28
 */
@SpringBootApplication
@Configurable

public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class);
    }
}
