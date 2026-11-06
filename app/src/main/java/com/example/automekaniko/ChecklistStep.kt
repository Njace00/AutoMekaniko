package com.example.automekaniko

data class ChecklistStep(
    val label: String,
    val info: String? = null,
    val warning: String? = null,
    val boltSize: String? = null
)
