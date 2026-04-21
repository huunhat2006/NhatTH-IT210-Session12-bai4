package com.restaurant.it210session12bai4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "hello";
    }
}

//Phần 1 – Phân tích
//Spring Boot quản lý cấu hình mặc định như nào?
//Spring Boot sử dụng:
//Auto-configuration + Default Properties
//Framework đã cài sẵn cấu hình mặc định
//server.port = 8080
//context-path = /
//Khi chạy app sẽ tự load config không cần setup thủ công
//
//có thể tìm thấy danh sách các cấu hình này ở: gõ service. sẽ được gợi ý
