package com.example.greetingcard.KotlinExercise

class TemperatureConverter {

    /**
     * 4. Conversor de temperatura
     * En el mundo, se usan tres escalas de temperatura principales: Celsius, Fahrenheit y Kelvin.
     *
     * En el código inicial que se proporciona en el siguiente fragmento de código, escribe un programa que convierta una temperatura de una escala a otra con estas fórmulas:
     *
     * De grados Celsius a Fahrenheit: °F = 9/5 (°C) + 32
     * Kelvin a Celsius: °C = K - 273.15
     * De Fahrenheit a Kelvin: K = 5/9 (°F - 32) + 273.15
     * Ten en cuenta que el método String.format("%.2f", /* measurement */ ) se usa para convertir un número en un tipo String con 2 decimales.
     *
     *
     */



    fun main() {
        printFinalTemperature(
            initialMeasurement = 27.0,
            initialUnit = "Celsius",
            finalUnit = "Fahrenheit",
            conversionFormula = { c -> c * 9 / 5 + 32 }
        )
        printFinalTemperature(
            initialMeasurement = 350.0,
            initialUnit = "Kelvin",
            finalUnit = "Celsius",
            conversionFormula = { k -> k -273.15 }
        )

        printFinalTemperature(
            initialMeasurement = 10.0,
            initialUnit = "Fahrenheit",
            finalUnit = "Kelvin",
            conversionFormula = { f -> 5.0/9.0 * (f-32) + 273.15  }
        )


    }


    fun printFinalTemperature(
        initialMeasurement: Double,
        initialUnit: String,
        finalUnit: String,
        conversionFormula: (Double) -> Double
    ) {
        val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement)) // two decimal places
        println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit.")
    }
}