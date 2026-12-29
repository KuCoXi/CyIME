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
        // 1 键声母 x、r 和 1 键韵母 i/ua/uan（优化映射：i 挪到 1 键、ia 挪到 4 键）。
        assertEquals("15", Xh9Scheme.code("xiang"))
        assertEquals("11", Xh9Scheme.code("xi"))
        assertEquals("14", Xh9Scheme.code("xia"))
        assertEquals("11", Xh9Scheme.code("ruan"))
        // 优化映射其余挪动：en→7 键、iu→3 键、uai→3 键。
        assertEquals("17", Xh9Scheme.code("en"))
        assertEquals("17", Xh9Scheme.code("ren"))
        assertEquals("53", Xh9Scheme.code("jiu"))
        assertEquals("53", Xh9Scheme.code("kuai"))
        assertEquals("87", Xh9Scheme.code("zhong"))
        assertEquals("28", Xh9Scheme.code("shu"))
        assertEquals("58", Xh9Scheme.code("jue"))
        assertEquals("58", Xh9Scheme.code("lve"))
        assertEquals("58", Xh9Scheme.code("lv"))
    }

    @Test fun profileIsNineKeyDoublePinyin() {
        // 已安装方案列表的分类标签走 profile.summary，必须是「双拼 · 九键」而不是 26 键。
        val profile = InputProfiles.current(Xh9Scheme.ID)
        assertEquals(InputLanguage.CHINESE, profile.language)
        assertEquals(InputScheme.DOUBLE_PINYIN, profile.scheme)
        assertEquals(InputLayout.T9, profile.layout)
        assertEquals("双拼 · 九键", profile.summary)
        assertEquals("t9", KeysConfigHelper.boundSectionForSchema(Xh9Scheme.ID))
        assertEquals("t9", KeysConfigHelper.codeLayoutForSchema(Xh9Scheme.ID))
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
