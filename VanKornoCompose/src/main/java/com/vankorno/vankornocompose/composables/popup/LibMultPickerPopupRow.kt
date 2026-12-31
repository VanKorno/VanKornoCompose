package com.vankorno.vankornocompose.composables.popup

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.vankorno.vankornocompose.composables.text.LibText
import com.vankorno.vankornocompose.sp1
import com.vankorno.vankornocompose.values.LibLambdas2.popupOFF
import com.vankorno.vankornocompose.values.MOD_MaxW
import com.vankorno.vankornohelpers.getCircleIcon

@Composable
fun LibMultPickerPopupRow(                                                      isPicked: Boolean,
                                                                                    text: String,
                                                                                 onClick: ()->Unit,
) {
    Row(
        MOD_MaxW
            .padding(vertical=12.dp)
            .clickable {
                onClick()
                popupOFF()
            }
        ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        Icon(
            modifier = Modifier.size(30.dp),
            painter = painterResource(id = getCircleIcon(isPicked)),
            tint = Color.White,
            contentDescription = null,
        )
        LibText(
            text = text,
            modifier = Modifier.padding(start=16.dp),
            size = 22.sp1(),
            bold = true,
            textAlign = TextAlign.Start,
        )
    }
}
