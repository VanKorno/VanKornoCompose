package com.vankorno.vankornocompose.vm

import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.lifecycle.SavedStateHandle


class VmTextPassword(                                                      ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                   val minSize: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = 1, onTextSet = onTextSet) {
    
    fun isValid(): Boolean {
        val len = text.length
        minSize?.let { if (len < it) return false }
        this@VmTextPassword.maxLength?.let { if (len > it) return false }
        return true
    }
}



class VmTextEmail(                                                         ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = 1, onTextSet = onTextSet) {
    
    fun isValid(): Boolean {
        val trimmed = text.trim()
        return trimmed.contains('@') && trimmed.substringAfter('@').contains('.')
    }
}

private const val HTTP_START = "http://"
private const val HTTPS_START = "https://"


class VmTextUrl(                                                           ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = 1, onTextSet = onTextSet) {
    
    fun normalizeUrl(                                          defaultScheme: String = HTTPS_START
    ) {
        if (text.isEmpty()) return
        if (!text.startsWith(HTTP_START) && !text.startsWith(HTTPS_START)) {
            text = defaultScheme + text
        }
    }
    
    fun isValid(): Boolean = text.startsWith(HTTP_START) || text.startsWith(HTTPS_START)
}



class VmTextHex(                                                           ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = 1, onTextSet = onTextSet) {
    
    override val additionalTextModifier: (String) -> String = { input ->
        input.filter { it.isDigit() || it in 'A'..'F' || it in 'a'..'f' }
    }
}


class VmTextUpperCase(                                                     ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                      maxLines: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = maxLines, onTextSet = onTextSet) {
    
    override val additionalTextModifier: (String)->String = { it.uppercase() }
}



class VmTextLowerCase(                                                     ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                      maxLines: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = maxLines, onTextSet = onTextSet) {
    
    override val additionalTextModifier: (String)->String = { it.lowercase() }
}



class VmTextTrimmed(                                                       ssh: SavedStateHandle,
                                                                           key: String,
                                                                       default: String = "",
                                                                     maxLength: Int? = null,
                                                                      maxLines: Int? = null,
                                                                     onTextSet: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = maxLines, onTextSet = onTextSet) {
    
    override val additionalTextModifier: (String)->String = { it.trim() }
}



private val DEFAULT_TAG_DELIMITERS = setOf(',', '\n', '\r')


class VmTextTag(                                            ssh: SavedStateHandle,
                                                            key: String,
                                                        default: String = "",
                                                      maxLength: Int? = null,
                                         private val delimiters: Set<Char> = DEFAULT_TAG_DELIMITERS,
                                          private val lowercase: Boolean = true,
                                                      onTextSet: (String)->Unit = {},
                                           private val onTagAdd: (String)->Unit = {},
) : VmText(ssh, key, default, maxLength = maxLength, maxLines = null, onTextSet = onTextSet) {
    
    override var text: String
        get() = super.text.let { if (lowercase) it.lowercase() else it }
        set(new) { super.text = new }
    
    override val additionalTextModifier: (String) -> String = { input ->
        processInput(input)
    }
    
    override val keyboardAction = KeyboardActionHandler { performDefaultAction ->
        if (!submit()) performDefaultAction()
    }
    
    fun getTag(): String = normalizeTag(super.text)
    
    fun submit(): Boolean {
        val tag = getTag()
        clear()
        if (tag.isEmpty()) return false
        onTagAdd(tag)
        return true
    }
    
    private fun processInput(                                                    input: String
    ): String {
        val lastDelimiterIdx = input.indexOfLast { it in delimiters }
        if (lastDelimiterIdx < 0) return input
        
        input.substring(0, lastDelimiterIdx)
            .split(*delimiters.toCharArray())
            .forEach { raw ->
                val tag = normalizeTag(raw)
                if (tag.isNotEmpty()) onTagAdd(tag)
            }
        
        return input.substring(lastDelimiterIdx + 1)
    }
    
    private fun normalizeTag(                                                      raw: String
    ): String {
        val trimmed = raw.trim()
        return if (lowercase) trimmed.lowercase() else trimmed
    }
}

