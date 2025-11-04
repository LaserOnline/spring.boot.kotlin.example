package com.restapi.spring.boot.kotlin.example.service
import com.restapi.spring.boot.kotlin.example.utils.model.TokenDTO
import com.restapi.spring.boot.kotlin.example.utils.model.UsersInputDTO
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class LogicService {
    fun processUser(user: UsersInputDTO) : TokenDTO {
        println("🧠 LogicService: Processing user ${user.username} ${user.password}")
        var token = UUID.randomUUID().toString()
        val response = TokenDTO(accessToken = token)
        return response;
    }
}