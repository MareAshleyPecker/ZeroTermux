package com.termux.zerocore.beautify

import com.example.xh_lib.utils.SaveData

/**
 * 美化设置：终端字体色 / 背景遮罩色。
 * 与 ColorSeekBar 共用同一套 SaveData 键。
 */
object ZtBeautifyColorHelper {

    const val KEY_FONT_COLOR = "font_color"
    const val KEY_FONT_COLOR_PROGRESS = "font_color_progress"
    const val KEY_BACK_COLOR = "back_color"
    const val KEY_BACK_COLOR_PROGRESS = "back_color_progress"

    fun readFontColorProgress(): Int? = readProgress(KEY_FONT_COLOR_PROGRESS)

    fun readBackColorProgress(): Int? = readProgress(KEY_BACK_COLOR_PROGRESS)

    fun readFontColorArgb(): Int? = readStoredColor(KEY_FONT_COLOR)

    fun readBackColorArgb(): Int? = readStoredColor(KEY_BACK_COLOR)

    /** UI：ColorSeekBar 拖动时写入。 */
    fun saveFontColorFromUi(color: Int, progress: Int) {
        persistColorPair(KEY_FONT_COLOR, KEY_FONT_COLOR_PROGRESS, color, progress)
    }

    fun saveBackColorFromUi(color: Int, progress: Int) {
        persistColorPair(KEY_BACK_COLOR, KEY_BACK_COLOR_PROGRESS, color, progress)
        applyAfterChange()
    }

    private fun persistColorPair(colorKey: String, progressKey: String, color: Int, progress: Int) {
        SaveData.saveStringOther(colorKey, color.toString())
        SaveData.saveStringOther(progressKey, progress.toString())
    }

    private fun applyAfterChange() {
        ZtBeautifySideEffects.applyBeautify()
    }

    private fun readProgress(key: String): Int? {
        val raw = SaveData.getStringOther(key) ?: return null
        if (raw.isEmpty() || raw == "def") return null
        return raw.toIntOrNull()
    }

    private fun readStoredColor(key: String): Int? {
        val raw = SaveData.getStringOther(key) ?: return null
        if (raw.isEmpty() || raw == "def") return null
        return raw.toIntOrNull()
    }
}
