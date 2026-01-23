package com.example.greetingcard.KotlinExercise

class InternetProfile {

    /**
     * 6. Perfil de Internet
     * A menudo, debes completar los perfiles de sitios web en línea que contienen campos obligatorios y no obligatorios. Por ejemplo, puedes agregar tu información personal y un vínculo a otras personas que te refirieron para que registraras tu perfil.
     *
     * En el código inicial que se proporciona en el siguiente fragmento de código, escribe un programa que imprima los detalles del perfil de una persona.
     */

    fun main() {
        val amanda = Person("Amanda", 33, "play tennis", null)
        val atiqah = Person("Atiqah", 28, "climb", amanda)

        amanda.showProfile()
        atiqah.showProfile()
    }


    class Person(val name: String, val age: Int, val hobby: String?, val referrer: Person?) {

        fun showProfile() {

            if (hobby != null) {
                if (referrer != null) {

                    println("Name: $name \nAge: $age \nLike to $hobby. Has a referrer named ${referrer.name}, who likes to ${referrer.hobby} \n ")

                } else {
                    println("Name: $name \nAge: $age \nLike to $hobby.  Doesn't have a referrer.\n ")
                }
            }

        }
    }
}