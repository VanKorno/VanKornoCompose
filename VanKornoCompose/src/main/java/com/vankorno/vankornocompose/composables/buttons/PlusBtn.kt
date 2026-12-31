package com.vankorno.vankornocompose.composables.buttons

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.vankorno.vankornocompose.composables.barBot.RoundBtnBorderW
import com.vankorno.vankornocompose.values.LibIcon

@Composable
fun RoundPlusBtn(                                                             color: Int,
                                                                               size: Dp = 90.dp,
                                                                        borderColor: Color? = null,
                                                                        onLongClick: ()->Unit = {},
                                                                            onClick: ()->Unit,
) = RoundPlusBtn(Color(color), size, borderColor, onLongClick, onClick)


@Composable
fun RoundPlusBtn(                                                             color: Color,
                                                                               size: Dp = 90.dp,
                                                                        borderColor: Color? = null,
                                                                        onLongClick: ()->Unit = {},
                                                                            onClick: ()->Unit,
) {
    RoundBtn(
        modifier = Modifier
            .size(size)
            .padding(2.dp)
        ,
        backgroundColor = color,
        borderColor = borderColor,
        borderWidth = if (borderColor != null) RoundBtnBorderW else 0.dp,
        onLongClick = onLongClick,
        onClick = onClick
    ) {
        Icon(
            modifier = Modifier
                .matchParentSize()
                .padding(2.dp)
            ,
            painter = painterResource(id = LibIcon.Plus),
            tint = Color.White,
            contentDescription = null
        )
    }
}
