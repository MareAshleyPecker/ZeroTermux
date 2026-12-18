package com.termux.zerocore.beautify

import android.graphics.Color
import com.example.xh_lib.utils.UUtils
import com.termux.shared.termux.extrakeys.ExtraKeysView
import com.termux.view.TerminalRenderer
import com.termux.zerocore.config.ztcommand.navigation.ZtForegroundActivityHolder
import com.termux.zerocore.utils.FileIOUtils

/**
 * 与左侧菜单「清空美化」相同：清除 SaveData 美化项、背景图/视频，并重置终端 UI。
 */
object ZtBeautifyClearHelper {

    fun clearAndApplyUi() {
        FileIOUtils.clearStyle()
        UUtils.getHandler().post { applyUiReset() }
    }

    private fun applyUiReset() {
        val activity = ZtForegroundActivityHolder.getTermuxActivity()
        if (activity != null) {
            activity.clearBeautifyStyle()
            return
        }
        applyStaticDefaults()
        ZtBeautifySideEffects.applyBeautify()
    }

    private fun applyStaticDefaults() {
        TerminalRenderer.COLOR_TEXT = Color.WHITE
        TerminalRenderer.TEXT_SHADOW_PROGRESS = 0
        ExtraKeysView.DEFAULT_BUTTON_TEXT_COLOR = Color.WHITE
    }
}
