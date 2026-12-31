package com.vankorno.vankornocompose.transl

import com.vankorno.vankornocompose.transl._transl.TrDelete
import com.vankorno.vankornohelpers.values.LibLangConst.ENG
import com.vankorno.vankornohelpers.values.LibLangConst.UKR
import org.junit.Assert.assertEquals
import org.junit.Test

class TranslTest {
    
    @Test
    fun `getTransl returns correct translation`() {
        assertEquals("Delete", TrDelete.translateInFlow(ENG))
        assertEquals("Видалити", TrDelete.translateInFlow(UKR))
    }
    
    @Test
    fun `getTransl defaults to ENG`() {
        assertEquals("Delete", TrDelete.translateInFlow(""))
        assertEquals("Delete", TrDelete.translateInFlow("ru"))
        assertEquals("Delete", TrDelete.translateInFlow("yo"))
    }
    
}
