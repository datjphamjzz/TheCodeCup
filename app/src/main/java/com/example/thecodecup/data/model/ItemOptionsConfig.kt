package com.example.thecodecup.data.model

object ItemOptionsConfig {

    val optionsByType: Map<ItemType, List<OptionDef>> = mapOf(
        ItemType.COFFEE to listOf(
            OptionDef(
                key = "size",
                label = "Size",
                required = true,
                choices = listOf(
                    OptionChoice("Small", "small", 0.0),
                    OptionChoice("Medium", "medium", 0.50),
                    OptionChoice("Large", "large", 1.00)
                )
            ),
            OptionDef(
                key = "shots",
                label = "Espresso Shots",
                required = true,
                choices = listOf(
                    OptionChoice("1 Shot", "1", 0.0),
                    OptionChoice("2 Shots", "2", 0.75),
                    OptionChoice("3 Shots", "3", 1.50)
                )
            ),
            OptionDef(
                key = "ice",
                label = "Ice",
                required = false,
                choices = listOf(
                    OptionChoice("None", "none", 0.0),
                    OptionChoice("Less", "less", 0.0),
                    OptionChoice("Normal", "normal", 0.0),
                    OptionChoice("Extra", "extra", 0.0)
                )
            ),
            OptionDef(
                key = "milk",
                label = "Milk",
                required = false,
                choices = listOf(
                    OptionChoice("Regular", "regular", 0.0),
                    OptionChoice("Oat", "oat", 0.50),
                    OptionChoice("Almond", "almond", 0.50),
                    OptionChoice("Soy", "soy", 0.50)
                )
            )
        ),
        ItemType.JUICE to listOf(
            OptionDef(
                key = "size",
                label = "Size",
                required = true,
                choices = listOf(
                    OptionChoice("Small", "small", 0.0),
                    OptionChoice("Medium", "medium", 0.50),
                    OptionChoice("Large", "large", 1.00)
                )
            ),
            OptionDef(
                key = "ice",
                label = "Ice",
                required = false,
                choices = listOf(
                    OptionChoice("None", "none", 0.0),
                    OptionChoice("Less", "less", 0.0),
                    OptionChoice("Normal", "normal", 0.0),
                    OptionChoice("Extra", "extra", 0.0)
                )
            )
        ),
        ItemType.DESSERT to listOf(
            OptionDef(
                key = "size",
                label = "Size",
                required = true,
                choices = listOf(
                    OptionChoice("Regular", "regular", 0.0),
                    OptionChoice("Large", "large", 1.50)
                )
            ),
            OptionDef(
                key = "topping",
                label = "Topping",
                required = false,
                choices = listOf(
                    OptionChoice("None", "none", 0.0),
                    OptionChoice("Whipped Cream", "whipped_cream", 0.75),
                    OptionChoice("Chocolate Sauce", "chocolate_sauce", 0.50),
                    OptionChoice("Caramel", "caramel", 0.50)
                )
            )
        ),
        ItemType.TEA to listOf(
            OptionDef(
                key = "size",
                label = "Size",
                required = true,
                choices = listOf(
                    OptionChoice("Small", "small", 0.0),
                    OptionChoice("Medium", "medium", 0.50),
                    OptionChoice("Large", "large", 1.00)
                )
            ),
            OptionDef(
                key = "ice",
                label = "Ice",
                required = false,
                choices = listOf(
                    OptionChoice("None", "none", 0.0),
                    OptionChoice("Less", "less", 0.0),
                    OptionChoice("Normal", "normal", 0.0),
                    OptionChoice("Extra", "extra", 0.0)
                )
            ),
            OptionDef(
                key = "sugar",
                label = "Sugar",
                required = false,
                choices = listOf(
                    OptionChoice("None", "none", 0.0),
                    OptionChoice("Less", "less", 0.0),
                    OptionChoice("Normal", "normal", 0.0),
                    OptionChoice("Extra", "extra", 0.0)
                )
            )
        )
    )

    fun getOptions(type: ItemType): List<OptionDef> = optionsByType[type].orEmpty()

    fun calculatePriceAdjustment(type: ItemType, selectedOptions: Map<String, String>): Double {
        val options = getOptions(type)
        var total = 0.0
        for (option in options) {
            val selectedValue = selectedOptions[option.key]
            if (selectedValue != null) {
                val choice = option.choices.find { it.value == selectedValue }
                total += choice?.priceAdjustment ?: 0.0
            }
        }
        return total
    }

    fun formatCustomizations(type: ItemType, selectedOptions: Map<String, String>): String {
        val options = getOptions(type)
        val parts = mutableListOf<String>()
        for (option in options) {
            val selectedValue = selectedOptions[option.key]
            if (selectedValue != null) {
                val choice = option.choices.find { it.value == selectedValue }
                val display = choice?.label ?: selectedValue
                parts.add("${option.label}: $display")
            }
        }
        return if (parts.isEmpty()) "Standard" else parts.joinToString(", ")
    }
}
