package com.kingzcheung.xime.settings

/**
 * XH9 九键双拼（starwing 的手机 9 键双拼方案搜索程序初始方案，2026-12-29 导入支持；
 * 优化映射版挪了 5 个韵母：i→1 键、ia→4 键、en→7 键、iu→3 键、uai→3 键，
 * 414 音节最大重码由 9 降到 7）：
 * 声母、韵母直接按 1–9 键分组，每字两键，1 键也是编码键（x、r、零声母和 i/ua/uan），
 * 不是 26 键双拼派生的九键版，[DoublePinyinScheme] 的字母键位表表达不了，所以单独一份。
 * Rime 方案文件 xh9_t9.schema.yaml 由导入包提供，词库共用 rime_ice；这里只管应用侧识别：
 * 键盘绑定、键位提示、左栏读音和 1 键当编码键。
 */
object Xh9Scheme {
    const val ID = "xh9_t9"
    const val NAME = "XH9九键双拼"

    fun isXh9(id: String) = id == ID

    /** 每键的声母（1 键的零声母写 ∅）；顺序同 gist 初始方案。 */
    val initialsByDigit: Map<Char, List<String>> = mapOf(
        '1' to listOf("x", "r", "∅"),
        '2' to listOf("b", "c", "sh"),
        '3' to listOf("d", "f", "ch"),
        '4' to listOf("g", "h"),
        '5' to listOf("j", "k", "l"),
        '6' to listOf("m", "n"),
        '7' to listOf("p", "q", "s"),
        '8' to listOf("t", "zh"),
        '9' to listOf("w", "y", "z"),
    )

    /** 每键的韵母（按词库拼写：jue 的 ue、lüe 的 ve、lü 的 v）；优化映射，见类注释。 */
    val finalsByDigit: Map<Char, List<String>> = mapOf(
        '1' to listOf("i", "ua", "uan"),
        '2' to listOf("a", "in", "ao"),
        '3' to listOf("e", "ai", "er", "iu", "uai"),
        '4' to listOf("eng", "ang", "ia"),
        '5' to listOf("an", "ing", "uang", "iang"),
        '6' to listOf("o", "uo", "ian", "iao"),
        '7' to listOf("ie", "ong", "iong", "en"),
        '8' to listOf("u", "v", "ui", "ue", "ve"),
        '9' to listOf("ei", "un", "ou"),
    )

    private val initialDigit: Map<String, Char> = initialsByDigit.entries
        .flatMap { (digit, initials) -> initials.filter { it != "∅" }.map { it to digit } }.toMap()
    private val finalDigit: Map<String, Char> = finalsByDigit.entries
        .flatMap { (digit, finals) -> finals.map { it to digit } }.toMap()

    /** 音节的两键数字编码；零声母第一键是 1。不是标准音节时为空。 */
    fun code(syllable: String): String? {
        if (syllable in DoublePinyinScheme.ZERO_SYLLABLES) {
            return finalDigit[syllable]?.let { "1$it" }
        }
        val initial = DoublePinyinScheme.SPECIAL_INITIALS.firstOrNull { syllable.startsWith(it) }
            ?: syllable.take(1).takeIf { it in initialDigit } ?: return null
        val first = initialDigit[initial] ?: return null
        val second = finalDigit[syllable.substring(initial.length)] ?: return null
        return "$first$second"
    }
}
