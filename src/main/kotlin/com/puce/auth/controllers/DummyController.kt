package com.puce.auth.controllers

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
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
    // ejemplos interacción con datos propios del usuario
    @GetMapping("/restricted")
    fun restricted(@AuthenticationPrincipal jwt: Jwt?): Response {
        val user: String = jwt?.getClaim<String>("username") ?: "desconocido"
        return Response(message = "Todo ok. Este es un endpoint restringido para el usuario $user")
    }
    // a este endpoint solo pueden acceder usuarios con rol ADMIN
    @PreAuthorize("hasRole('ROLE_admin')")
    @GetMapping("/admin")
    fun admin(): Response {
        return Response("This is an admin endpoint.")
    }

    @PreAuthorize("hasAnyRole('ROLE_admin', 'ROLE_manager')")
    @GetMapping("/restricted/sensitive")
    fun sensitiveData(): Response {
        return Response("Todo ok. Este es un endpoint solo para admins y managers")
    }
}

data class Response(val message: String)
