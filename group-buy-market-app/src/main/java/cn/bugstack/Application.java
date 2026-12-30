package cn.bugstack;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

@SpringBootApplication
@Configurable
//启用 Spring 的定时任务支持
//让 Spring 容器能够识别 @Scheduled 注解，并在后台启动定时任务调度器（TaskScheduler）
@EnableScheduling
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class);
    }
}
