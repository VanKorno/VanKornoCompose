package com.vankorno.vankornocompose.composables.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.vankorno.vankornocompose.actions.applyIf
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
    Box(
        Modifier
            .size(size)
            .padding(2.dp)
            .clip(CircleShape)
            .background(color, CircleShape)
            .applyIf(borderColor != null) {
                border(RoundBtnBorderW, borderColor!!, CircleShape)
            }
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            )
        ,
        contentAlignment = Alignment.Center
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
