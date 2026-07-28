package com.example.thecodecup.data.model

data class OptionDef(
    val key: String,
    val label: String,
    val choices: List<OptionChoice>,
    val required: Boolean
)

data class OptionChoice(
    val label: String,
    val value: String,
    val priceAdjustment: Double
)
