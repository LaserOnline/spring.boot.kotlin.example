package com.restapi.spring.boot.kotlin.example.controller
import com.restapi.spring.boot.kotlin.example.utils.model.HelloDTO
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/data")
class GetController {
    @GetMapping("/hello")
    fun sayHello(): HelloDTO {
        var data = HelloDTO("Welcome Kotlin")
        return data
    }
}