package com.puce.auth.controllers

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping


@RestController
@RequestMapping("/api")
class DummyController {

    // a este endpoint cualquiera puede acceder
    // ejemplo: health, mostrar catalogos que no sean llenos de datos sensibles
    @GetMapping("/public")
    fun public(): Response {
        return Response("This is a public endpoint.")
    }
    // a este endpoint solo pueden acceder usuarios autenticados
    //
    @GetMapping("/restricted")
    fun restricted(): Response {
        return Response("This is a restricted endpoint.")
    }
    // a este endpoint solo pueden acceder usuarios con rol ADMIN
    @PreAuthorize("hasRole('ROLE_admin')")
    @GetMapping("/admin")
    fun admin(): Response {
        return Response("This is an admin endpoint.")
    }
}

data class Response(val message: String)
