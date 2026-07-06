package rj.periodictable.ui.theme

import androidx.compose.ui.graphics.Color
import rj.periodictable.data.ElementCategory

val DeepBlue = Color(0xFF1A237E)
val MediumBlue = Color(0xFF283593)
val LightBlue = Color(0xFF3949AB)
val SurfaceDark = Color(0xFF121212)
val CardDark = Color(0xFF1E1E2E)
val TextPrimary = Color(0xFFE8E8E8)
val TextSecondary = Color(0xFFB0B0B0)

fun categoryColor(category: ElementCategory): Color = when (category) {
    ElementCategory.ALKALI_METAL -> Color(0xFFFF6B6B)
    ElementCategory.ALKALINE_EARTH_METAL -> Color(0xFFFFBE76)
    ElementCategory.TRANSITION_METAL -> Color(0xFFFFD93D)
    ElementCategory.POST_TRANSITION_METAL -> Color(0xFF6BCB77)
    ElementCategory.METALLOID -> Color(0xFF4D96FF)
    ElementCategory.NONMETAL -> Color(0xFF9B59B6)
    ElementCategory.HALOGEN -> Color(0xFF00CEC9)
    ElementCategory.NOBLE_GAS -> Color(0xFFE056A0)
    ElementCategory.LANTHANIDE -> Color(0xFF74B9FF)
    ElementCategory.ACTINIDE -> Color(0xFFA29BFE)
    ElementCategory.UNKNOWN -> Color(0xFF636E72)
}
