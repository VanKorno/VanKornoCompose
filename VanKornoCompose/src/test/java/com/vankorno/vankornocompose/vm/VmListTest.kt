package com.vankorno.vankornocompose.vm

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VmListTest {
    
    @Test
    fun testVmListAddAndRemoveOperations() {
        val vmList = VmList(listOf("a"))
        assertEquals(listOf("a"), vmList.value)
        
        vmList.add("b")
        assertEquals(listOf("a", "b"), vmList.value)
        
        vmList.add(0, "start")
        assertEquals(listOf("start", "a", "b"), vmList.value)
        
        assertFalse(vmList.addIfAbsent("a"))
        assertEquals(listOf("start", "a", "b"), vmList.value)
        
        assertTrue(vmList.addIfAbsent("c"))
        assertEquals(listOf("start", "a", "b", "c"), vmList.value)
        
        vmList.addAll(listOf("d", "e"))
        assertEquals(listOf("start", "a", "b", "c", "d", "e"), vmList.value)
        
        vmList.addAll("f", "g")
        assertEquals(listOf("start", "a", "b", "c", "d", "e", "f", "g"), vmList.value)
        
        vmList.addAll(1, listOf("x", "y"))
        assertEquals(listOf("start", "x", "y", "a", "b", "c", "d", "e", "f", "g"), vmList.value)
        
        vmList.remove("x")
        assertEquals(listOf("start", "y", "a", "b", "c", "d", "e", "f", "g"), vmList.value)
        
        vmList.removeAll(listOf("y", "g"))
        assertEquals(listOf("start", "a", "b", "c", "d", "e", "f"), vmList.value)
        
        vmList.removeAll("e", "f")
        assertEquals(listOf("start", "a", "b", "c", "d"), vmList.value)
        
        assertEquals("start", vmList.removeAt(0))
        assertEquals(listOf("a", "b", "c", "d"), vmList.value)
        
        assertEquals("a", vmList.removeFirst())
        assertEquals("d", vmList.removeLast())
        assertEquals(listOf("b", "c"), vmList.value)
        
        vmList.removeAll { it == "b" }
        assertEquals(listOf("c"), vmList.value)
        
        assertEquals("c", vmList.removeFirstOrNull())
        assertNull(vmList.removeFirstOrNull())
        assertNull(vmList.removeLastOrNull())
        assertTrue(vmList.isEmpty())
        
        vmList.addAll("1", "2")
        assertTrue(vmList.isNotEmpty())
        vmList.clear()
        assertTrue(vmList.isEmpty())
        
        vmList.add("temp")
        vmList.reset()
        assertEquals(listOf("a"), vmList.value)
    }
    
    @Test
    fun testVmListAccessTransformAndReorderOperations() {
        val vmList = VmList(listOf("b", "a", "c", "a"))
        
        assertEquals(4, vmList.size)
        assertEquals("b", vmList[0])
        assertNull(vmList.getOrNull(99))
        assertTrue("a" in vmList)
        assertFalse("z" in vmList)
        
        vmList[0] = "B"
        assertEquals(listOf("B", "a", "c", "a"), vmList.value)
        
        vmList.updateAt(2) { it.uppercase() }
        assertEquals(listOf("B", "a", "C", "a"), vmList.value)
        
        vmList.replace("a", "x")
        assertEquals(listOf("B", "x", "C", "a"), vmList.value)
        
        vmList.replaceIf({ it == "a" || it == "x" }) { it.uppercase() }
        assertEquals(listOf("B", "X", "C", "A"), vmList.value)
        
        vmList.replaceAll { it.lowercase() }
        assertEquals(listOf("b", "x", "c", "a"), vmList.value)
        
        vmList.toggle("z")
        assertEquals(listOf("b", "x", "c", "a", "z"), vmList.value)
        vmList.toggle("z")
        assertEquals(listOf("b", "x", "c", "a"), vmList.value)
        
        vmList.move(0, 2)
        assertEquals(listOf("x", "c", "b", "a"), vmList.value)
        
        vmList.swap(0, 3)
        assertEquals(listOf("a", "c", "b", "x"), vmList.value)
        
        vmList.sort()
        assertEquals(listOf("a", "b", "c", "x"), vmList.value)
        
        vmList.sortDescending()
        assertEquals(listOf("x", "c", "b", "a"), vmList.value)
        
        vmList.sortBy { it }
        assertEquals(listOf("a", "b", "c", "x"), vmList.value)
        
        vmList.add("a")
        vmList.distinct()
        assertEquals(listOf("a", "b", "c", "x"), vmList.value)
        
        vmList.mutate {
            clear()
            add("done")
        }
        assertEquals(listOf("done"), vmList.value)
    }
    
    @Test
    fun testVmSavedList() {
        val ssh = SavedStateHandle()
        val pickedTags = VmSavedList(ssh, "pickedTags", listOf("kotlin"))
        
        assertEquals(listOf("kotlin"), pickedTags.value)
        
        pickedTags.add("compose")
        assertEquals(listOf("kotlin", "compose"), pickedTags.value)
        assertEquals(listOf("kotlin", "compose"), ssh["pickedTags"])
        
        pickedTags.toggle("compose")
        assertEquals(listOf("kotlin"), pickedTags.value)
        assertEquals(listOf("kotlin"), ssh["pickedTags"])
    }
}
