package com.billiards.app;

import com.billiards.app.entity.User;
import com.billiards.app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BilliardsApplication {

    public static void main(String[] args) {
        SpringApplication.run(BilliardsApplication.class, args);
    }

    // 新增这段代码：在程序启动后自动检查并插入测试账号
    @Bean
    public CommandLineRunner initData(UserRepository userRepository) {
        return args -> {
            // 如果查不到 demo 账号，就自动创建一个
            if (userRepository.findByUsername("demo").isEmpty()) {
                User demo = new User();
                demo.setUsername("demo");
                demo.setPassword("123456");
                demo.setNickname("演示用户");
                demo.setBio("台球爱好者，业余高手，欢迎约战！");
                demo.setJoinDate(LocalDate.now());
                userRepository.save(demo);
            }

            // 如果查不到 admin 账号，也自动创建一个
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("123456");
                admin.setNickname("管理员");
                admin.setBio("平台管理员，各水平欢迎切磋。");
                admin.setJoinDate(LocalDate.now());
                userRepository.save(admin);
            }

            System.out.println("✅ 测试账号 (demo/admin) 已自动初始化就绪！");
        };
    }
}