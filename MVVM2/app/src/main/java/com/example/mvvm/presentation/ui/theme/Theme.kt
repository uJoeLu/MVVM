package com.example.mvvm.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ui.theme/Theme.kt

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    secondary = SecondaryDark,
    background = Color.Black,
    onBackground = Color.White, // Adicionado para visibilidade
    onPrimary = Color.Black
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    secondary = SecondaryLight,
    background = Color.White,
    onBackground = Color.Black, // Adicionado para visibilidade
    onPrimary = Color.White

    /* Outras cores padrão podem ser sobrescritas aqui */
)

@Composable
fun MeuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Aplicando a tipografia
        content = content      // Aplicando o conteúdo (sua UI)
    )
}