package com.kingzcheung.xime.settings

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Xh9SchemeTest {
    @Test fun everySyllableHasTwoDigitCode() {
        for (syllable in DoublePinyinScheme.SYLLABLES) {
            val code = Xh9Scheme.code(syllable)
            assertNotNull("$syllable 没有 XH9 编码", code)
            assertTrue("$syllable 编码不是两键数字：$code", code!!.matches(Regex("[1-9]{2}")))
        }
    }

    @Test fun zeroInitialAndOneKeyExamples() {
        // 零声母第一键是 1：爱 ai、安 an、昂 ang、而 er。
        assertEquals("13", Xh9Scheme.code("ai"))
        assertEquals("15", Xh9Scheme.code("an"))
        assertEquals("14", Xh9Scheme.code("ang"))
        assertEquals("13", Xh9Scheme.code("er"))
        // 1 键声母 x、r 和 1 键韵母 ia/ua/uan。
        assertEquals("15", Xh9Scheme.code("xiang"))
        assertEquals("11", Xh9Scheme.code("xia"))
        assertEquals("11", Xh9Scheme.code("ruan"))
        assertEquals("87", Xh9Scheme.code("zhong"))
        assertEquals("28", Xh9Scheme.code("shu"))
        assertEquals("58", Xh9Scheme.code("jue"))
        assertEquals("58", Xh9Scheme.code("lve"))
        assertEquals("58", Xh9Scheme.code("lv"))
    }

    @Test fun mappingCoversAllInitialsAndFinals() {
        val initials = Xh9Scheme.initialsByDigit.values.flatten().filter { it != "∅" }
        assertEquals(23, initials.size)
        assertEquals(initials.size, initials.toSet().size)
        val finals = Xh9Scheme.finalsByDigit.values.flatten()
        assertEquals(34, finals.size)
        assertEquals(finals.size, finals.toSet().size)
    }
}
