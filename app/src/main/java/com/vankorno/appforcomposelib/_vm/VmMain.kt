package com.vankorno.appforcomposelib._vm

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.vankorno.vankornocompose.vm.VmText
import com.vankorno.vankornocompose.vm.VmTextNum

class VmMain(                                                                 ssh: SavedStateHandle
) : ViewModel() {
    
    val inputSingleLine = VmText(ssh, "inputSingleLine")
    
    val input1 = VmText(ssh, "input1")
    
    val inputNum1 = VmTextNum(ssh, "inputNum1")
    
    val inputSingleDigit = VmTextNum(ssh, "inputSingleDigit", maxLength = 1)
    
    
    private val focusFields by lazy {
        listOf(inputSingleLine, input1, inputNum1, inputSingleDigit)
    }
    private var focusCycleIndex = -1
    
    fun switchFocus() {
        val activeIdx = focusFields.indexOfFirst { it.hasFocus.value }
        val nextIdx = if (activeIdx >= 0) {
            (activeIdx + 1) % focusFields.size
        } else {
            (focusCycleIndex + 1) % focusFields.size
        }
        focusCycleIndex = nextIdx
        focusFields[nextIdx].requestFocus()
    }
    
    fun clearFocus() {
        val activeIdx = focusFields.indexOfFirst { it.hasFocus.value }
        if (activeIdx >= 0) {
            focusFields[activeIdx].clearFocus()
        } else {
            focusFields.getOrNull(focusCycleIndex)?.clearFocus()
        }
        focusCycleIndex = -1
    }
}
