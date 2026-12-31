package com.vankorno.vankornocompose.composables.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import com.vankorno.vankornocompose.LibScreen.Companion.smallUI
import com.vankorno.vankornocompose.theme_main.LibColor

@Composable
fun LibText(                                                 text: String,
                                                         modifier: Modifier = Modifier,
                                                             size: TextUnit = TextUnit.Unspecified,
                                                       lineHeight: TextUnit = TextUnit.Unspecified,
                                                            color: Color = LibColor.WhiteText.color,
                                                             bold: Boolean = false,
                                                           italic: Boolean = false,
                                                         maxLines: Int = Int.MAX_VALUE,
                                                        textAlign: TextAlign = TextAlign.Start,
                                                        minShadow: Float = 0f,
) {
    Text(
        text = text,
        modifier = modifier,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
        color = color,
        fontSize = size,
        lineHeight = lineHeight,
        maxLines = maxLines,
        textAlign = textAlign,
        style = getShadowStyle(minShadow)
    )
}


@Composable
fun LibText(                                                 text: AnnotatedString,
                                                         modifier: Modifier = Modifier,
                                                             size: TextUnit = TextUnit.Unspecified,
                                                       lineHeight: TextUnit = TextUnit.Unspecified,
                                                            color: Color = LibColor.WhiteText.color,
                                                             bold: Boolean = false,
                                                           italic: Boolean = false,
                                                         maxLines: Int = Int.MAX_VALUE,
                                                        textAlign: TextAlign = TextAlign.Start,
                                                        minShadow: Float = 0f,
) {
    Text(
        text = text,
        modifier = modifier,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
        color = color,
        fontSize = size,
        lineHeight = lineHeight,
        maxLines = maxLines,
        textAlign = textAlign,
        style = getShadowStyle(minShadow)
    )
}


@Composable
private fun getShadowStyle(                                                    minShadow: Float
): TextStyle {
    if (minShadow <= 0f) return TextStyle()
    
    val shadowOffset = if (smallUI) minShadow else minShadow + 3f
    
    return TextStyle(
        shadow = Shadow(
            color = Color.Black,
            offset = Offset(shadowOffset, shadowOffset),
            blurRadius = (minShadow * 1.5f).coerceIn(4f, 10f)
        )
    )
}
