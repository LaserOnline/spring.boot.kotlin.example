package com.restapi.spring.boot.kotlin.example.controller

import com.restapi.spring.boot.kotlin.example.service.LogicService
import com.restapi.spring.boot.kotlin.example.utils.model.TokenDTO
import com.restapi.spring.boot.kotlin.example.utils.model.UsersInputDTO
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/send")
class PostController (
    private val logicService: LogicService
){
    @PostMapping("/input")
    fun send(@RequestBody user: UsersInputDTO): TokenDTO {
        return logicService.processUser(user)
    }
}