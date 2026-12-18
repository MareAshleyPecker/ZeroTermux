package com.termux.zerocore.beautify

import com.example.xh_lib.utils.UUtils
import com.termux.app.TermuxActivity
import com.termux.zerocore.config.ztcommand.navigation.ZtForegroundActivityHolder

/** 美化配置写入后的即时副作用。 */
object ZtBeautifySideEffects {

    fun applyBeautify() {
        UUtils.getHandler().post {
            val activity = ZtForegroundActivityHolder.get()
            if (activity is TermuxActivity) {
                activity.initColorConfig()
                activity.getTerminalView()?.invalidate()
            }
        }
    }
}
