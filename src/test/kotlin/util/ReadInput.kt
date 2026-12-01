package util

import java.io.FileNotFoundException

fun readInput(name: String) =
    object {}::class.java
        .getResourceAsStream("/$name.txt")
        ?.bufferedReader()
        ?.readLines() ?: throw FileNotFoundException()

fun readInputAsInt(name: String) = readInput(name).map(String::toInt)
