package com.example.donhang

fun String.chuanHoaTen_2346(): String = trim()
fun String.vietTatTen_2346(): String = trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.joinToString("") { it.first().toString().uppercase()}