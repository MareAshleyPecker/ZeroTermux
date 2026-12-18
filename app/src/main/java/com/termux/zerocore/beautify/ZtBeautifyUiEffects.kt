package com.termux.zerocore.beautify

import android.view.View
import com.termux.app.TermuxActivity
import com.termux.zerocore.config.mainmenu.config.SnowflakeClickConfig
import com.termux.zerocore.ftp.utils.UserSetManage

/**
 * 按 ZTUserBean 同步终端特效 UI，保证 firework / 雪花 View 与设置状态一致。
 */
object ZtBeautifyUiEffects {

    @JvmStatic
    fun syncBeautifyUiFromBean(activity: TermuxActivity) {
        val bean = UserSetManage.get().getZTUserBean()
        if (bean.isRainShow && bean.isSnowflakeShow) {
            bean.isSnowflakeShow = false
            UserSetManage.get().setZTUserBean(bean)
        }
        if (bean.isRainShow) {
            activity.xue_fragment?.removeAllViews()
            setFireworkVisible(activity, true)
        } else {
            setFireworkVisible(activity, false)
            if (bean.isSnowflakeShow) {
                SnowflakeClickConfig().initViewStatus(activity)
            } else {
                activity.xue_fragment?.removeAllViews()
            }
        }
    }

    private fun setFireworkVisible(activity: TermuxActivity, visible: Boolean) {
        val firework = activity.firework_view ?: return
        if (visible) {
            firework.visibility = View.VISIBLE
            firework.onResume()
        } else {
            firework.onPause()
            firework.visibility = View.GONE
        }
    }
}
