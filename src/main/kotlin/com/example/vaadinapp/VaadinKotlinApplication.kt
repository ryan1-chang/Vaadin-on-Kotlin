package com.example.vaadinapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class VaadinKotlinApplication

fun main(args: Array<String>) {
    runApplication<VaadinKotlinApplication>(*args)
}
