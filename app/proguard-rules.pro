# Wear OS specific rules
-keepattributes *Annotation*

# Keep Compose
-keep class androidx.compose.** { *; }

# Keep Wear Compose
-keep class androidx.wear.compose.** { *; }

# Keep element data classes
-keep class rj.periodictable.data.** { *; }
