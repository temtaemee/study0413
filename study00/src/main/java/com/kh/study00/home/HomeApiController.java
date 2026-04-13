package com.kh.study00.home;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/home")
@RestController
@Slf4j
@RequiredArgsConstructor
@CrossOrigin
public class HomeApiController {

    @GetMapping
    public String home() {
        return "home";
    }


}
