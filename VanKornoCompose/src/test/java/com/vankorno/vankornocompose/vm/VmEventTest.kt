package com.vankorno.vankornocompose.vm

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VmEventTest {
    
    @Test
    fun testVmEventFireDeliversToActiveCollector() = runBlocking {
        val event = VmEvent()
        var count = 0
        
        val job = launch(start = CoroutineStart.UNDISPATCHED) {
            event.flow.collect { count++ }
        }
        
        event.fire()
        yield()
        assertEquals(1, count)
        
        assertTrue(event.tryEmit())
        yield()
        assertEquals(2, count)
        
        job.cancel()
    }
    
    @Test
    fun testVmEventProFireWithoutScopeDeliversToActiveCollector() = runBlocking {
        val event = VmEventPro<String>()
        val received = mutableListOf<String>()
        
        val job = launch(start = CoroutineStart.UNDISPATCHED) {
            event.flow.collect { received.add(it) }
        }
        
        event.fire("focus")
        yield()
        assertEquals(listOf("focus"), received)
        
        job.cancel()
    }
}
