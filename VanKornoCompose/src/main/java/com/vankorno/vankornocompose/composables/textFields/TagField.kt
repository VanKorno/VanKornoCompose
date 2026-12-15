package com.vankorno.vankornocompose.composables.textFields

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import com.vankorno.vankornocompose.sp1
import com.vankorno.vankornocompose.values.MOD_MaxW
import com.vankorno.vankornocompose.vm.VmTextTag

@Composable
fun WhiteTagField(                                               vmText: VmTextTag,
                                                               modifier: Modifier = MOD_MaxW,
                                                               fontSize: TextUnit = 26.sp1(),
                                                                   hint: String = "",
                                                                 center: Boolean = false,
                                                             capitalize: Boolean = false,
                                                            autoCorrect: Boolean = false,
                                                              imeAction: ImeAction = ImeAction.Done,
) {
    LibBasicTextField(
        vmText = vmText,
        modifier = modifier,
        contentAlignment =  if (center)
                                Alignment.Center
                            else
                                Alignment.CenterStart,
        textStyle = TextStyle(
            color = Color.Black,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            textAlign = if (center)
                            TextAlign.Center
                        else
                            TextAlign.Start
        ),
        hint = hint,
        lineQuantRange = 1..1,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            capitalization = if (capitalize)
                                KeyboardCapitalization.Sentences
                            else
                                KeyboardCapitalization.None,
            autoCorrectEnabled = autoCorrect,
            imeAction = imeAction,
        ),
    )
}
