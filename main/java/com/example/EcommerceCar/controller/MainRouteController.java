package com.example.EcommerceCar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainRouteController {

        @GetMapping("/index")
        public String index() {
            return "forward:/pages/login.html";
        }

        @GetMapping("/home")
        public String home() {
            return "forward:/pages/home.html";
        }

        @GetMapping("/produto")
        public String produto() {
            return "forward:/pages/genericProduct.html";
        }
}

