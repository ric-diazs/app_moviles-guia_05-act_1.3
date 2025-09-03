//package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// Se crea la clase de datos 'PerfilUsuario'
data class PerfilUsuario(val nombreUsuario: String, val email: String)

// Se crea la clase sellada
sealed class ResultadoLogin

data class Exito(val perfil: PerfilUsuario): ResultadoLogin()
data class Error(val mensaje: String): ResultadoLogin()
object Autenticando: ResultadoLogin()

// Declaracion de funcion asincronica 'autenticarUsuario()'
suspend fun autenticarUsuario(usuario: String, contrasena: String): ResultadoLogin {
    // Espera de 2 segundos (2000 milisegundos)
    delay(2000L)

    if((usuario == "admin") and (contrasena == "1234")) {
        val perfilEjemplo = PerfilUsuario("rick", "rick@mail.com")

        return Exito(perfilEjemplo)
    }

    return Error("Credenciales incorrectas")
}

// Funcion principal
fun main() = runBlocking {
    println("Estado: Autenticando...")

    // Usuario para obtener mensaje de exito
    val usuario: ResultadoLogin = autenticarUsuario("admin", "1234")

    // Usuario para obtener mensaje de error.
    //val usuario: ResultadoLogin = autenticarUsuario("usuario", "0000")

    // Manejo de resultados.
    when(usuario) {
        // Ejecucion original de caso Exito
        //is Exito -> println("Nombre: ${usuario.perfil.nombreUsuario}\nEmail: ${usuario.perfil.email}")

        // Ejecucion de caso Exito con funcion de ambito (scope function) 'let'
        is Exito -> usuario.let {
            println("Nombre: ${it.perfil.nombreUsuario}\nEmail: ${it.perfil.email}")
        }

        is Error -> println(usuario.mensaje)

        Autenticando -> println("Autenticando aun...")
    }
}