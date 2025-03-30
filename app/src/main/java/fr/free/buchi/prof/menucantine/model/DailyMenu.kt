package fr.free.buchi.prof.menucantine.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Data class that defines a menu which includes a date, dessert, plat, entree and dateTxt.
 */
@Serializable
data class DailyMenu(
    val date: String,
    val dessert: String,
    val plat: String,
    val entree: String,
    @SerialName("date_txt") val dateTxt: String
)
