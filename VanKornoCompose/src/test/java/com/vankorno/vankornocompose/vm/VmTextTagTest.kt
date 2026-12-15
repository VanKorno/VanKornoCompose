package com.vankorno.vankornocompose.vm

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VmTextTagTest {
    
    private fun VmTextTag.simulateTyping(                                         text: String
    ) {
        value.edit {
            replace(0, length, text)
            with(inputTransform) { transformInput() }
        }
    }
    
    @Test
    fun testCommaAndNewlineSubmitTagsAndClearField() {
        val ssh = SavedStateHandle()
        val tags = VmSavedList<String>(ssh, "tags")
        val tagInput = VmTextTag(ssh, "tagInput") { tag ->
            tags.addIfAbsent(tag)
        }
        
        // Allows capital letters in the UI field while typing
        tagInput.simulateTyping("Kotlin")
        assertEquals("Kotlin", tagInput.value.text.toString())
        // Returns lowercase when read
        assertEquals("kotlin", tagInput.text)
        assertEquals("kotlin", tagInput.getTag())
        assertTrue(tags.isEmpty())
        
        // Comma submits the trimmed, lowercased tag and clears the field
        tagInput.simulateTyping("Kotlin,")
        assertEquals("", tagInput.value.text.toString())
        assertEquals(listOf("kotlin"), tags.value)
        
        // Newline submits too
        tagInput.simulateTyping("  Compose \n")
        assertEquals("", tagInput.value.text.toString())
        assertEquals(listOf("kotlin", "compose"), tags.value)
        
        // Stray delimiters or whitespace-only input are ignored and cleared
        tagInput.simulateTyping("  , \n ")
        assertEquals(" ", tagInput.value.text.toString())
        assertEquals(listOf("kotlin", "compose"), tags.value)
    }
    
    @Test
    fun testPasteMultipleTagsAndTrailingWord() {
        val ssh = SavedStateHandle()
        val tags = mutableListOf<String>()
        val tagInput = VmTextTag(ssh, "tagInput") { tags.add(it) }
        
        tagInput.simulateTyping("Android, Jetpack, Compose")
        assertEquals(listOf("android", "jetpack"), tags)
        assertEquals(" Compose", tagInput.value.text.toString())
        assertEquals("compose", tagInput.getTag())
        assertEquals(" compose", tagInput.text)
        
        // CRLF newline handling and maxLength doesn't swallow trailing comma
        val limitedInput = VmTextTag(ssh, "limited", maxLength = 5) { tags.add(it) }
        limitedInput.simulateTyping("12345,")
        assertEquals("", limitedInput.value.text.toString())
        assertEquals(listOf("android", "jetpack", "12345"), tags)
    }
    
    @Test
    fun testKeyboardActionAndSubmit() {
        val ssh = SavedStateHandle()
        val tags = mutableListOf<String>()
        val tagInput = VmTextTag(ssh, "tagInput") { tags.add(it) }
        
        var defaultActionCalled = false
        tagInput.keyboardAction.onKeyboardAction { defaultActionCalled = true }
        assertTrue(defaultActionCalled)
        assertTrue(tags.isEmpty())
        
        defaultActionCalled = false
        tagInput.simulateTyping("  MyTag  ")
        tagInput.keyboardAction.onKeyboardAction { defaultActionCalled = true }
        assertFalse(defaultActionCalled)
        assertEquals(listOf("mytag"), tags)
    }
    
    @Test
    fun testCustomDelimitersAndPreserveCaseOption() {
        val ssh = SavedStateHandle()
        val tags = mutableListOf<String>()
        val tagInput = VmTextTag(
            ssh = ssh,
            key = "custom",
            delimiters = setOf(';', ' '),
            lowercase = false,
        ) { tags.add(it) }
        
        tagInput.simulateTyping("TagOne;TagTwo ")
        assertEquals(listOf("TagOne", "TagTwo"), tags)
        assertEquals("", tagInput.value.text.toString())
        
        tagInput.simulateTyping("CamelCase")
        assertEquals("CamelCase", tagInput.text)
    }
}
