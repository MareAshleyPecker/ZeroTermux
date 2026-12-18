package com.termux.zerocore.settings

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.SwitchCompat
import androidx.cardview.widget.CardView
import com.example.xh_lib.utils.UUtils
import com.termux.R
import com.termux.zerocore.dialog.KeyWordFunDialog
import com.termux.zerocore.ftp.utils.UserSetManage
import com.termux.zerocore.guide.TermuxGuideActivity
import com.termux.zerocore.guide.TermuxGuideActivity.Companion.GUIDE_CREATE_FOLDER
import com.termux.zerocore.guide.TermuxGuideActivity.Companion.GUIDE_EXTRA
import com.termux.zerocore.guide.TermuxGuideActivity.Companion.GUIDE_EXTRA_JUMP_OTHER

class ZeroTermuxSettingsActivity : BaseTitleActivity() {

    private val inputMethodTriggerCloseSwitch by lazy { findViewById<SwitchCompat>(R.id.input_method_trigger_close_switch) }
    private val inputMethodTriggerCloseLl by lazy { findViewById<LinearLayout>(R.id.input_method_trigger_close_ll) }

    private val styleTriggerOffSwitch by lazy { findViewById<SwitchCompat>(R.id.style_trigger_off_switch) }
    private val styleTriggerOffLl by lazy { findViewById<LinearLayout>(R.id.style_trigger_off_ll) }

    private val isToolShowSwitch by lazy { findViewById<SwitchCompat>(R.id.is_tool_show_switch) }
    private val isToolShowLl by lazy { findViewById<LinearLayout>(R.id.is_tool_show_ll) }

    private val volumeFunctionSwitch by lazy { findViewById<SwitchCompat>(R.id.volume_function_switch) }
    private val volumeFunctionLl by lazy { findViewById<LinearLayout>(R.id.volume_function_ll) }

    private val editorWordWrapSwitch by lazy { findViewById<SwitchCompat>(R.id.editor_word_wrap_switch) }
    private val editorWordWrapLl by lazy { findViewById<LinearLayout>(R.id.editor_word_wrap_ll) }

    private val terminalHorizontalScrollSwitch by lazy { findViewById<SwitchCompat>(R.id.terminal_horizontal_scroll_switch) }
    private val terminalHorizontalScrollLl by lazy { findViewById<LinearLayout>(R.id.terminal_horizontal_scroll_ll) }

    private val terminalHorizontalWidthMultipleLl by lazy { findViewById<LinearLayout>(R.id.terminal_horizontal_width_multiple_ll) }
    private val terminalHorizontalWidthMultipleValue by lazy { findViewById<TextView>(R.id.terminal_horizontal_width_multiple_value) }

    private val terminalLockPortraitSwitch by lazy { findViewById<SwitchCompat>(R.id.terminal_lock_portrait_switch) }
    private val terminalLockPortraitLl by lazy { findViewById<LinearLayout>(R.id.terminal_lock_portrait_ll) }

    private val mSettingsKeywordFunCardViewLayout by lazy { findViewById<CardView>(R.id.settings_keyword_fun_card) }
    private val mSettingsKeywordFunTextView by lazy { findViewById<TextView>(R.id.settings_keyword_fun_text_summary) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_zero_termux_settings)
        setBaseTitle(UUtils.getString(R.string.zt_settings))
        initView()
        initStatus()
    }

    private fun initView() {
        setSwitchStatus(inputMethodTriggerCloseSwitch, inputMethodTriggerCloseLl)
        setSwitchStatus(styleTriggerOffSwitch, styleTriggerOffLl)
        setSwitchStatus(isToolShowSwitch, isToolShowLl)
        setSwitchStatus(volumeFunctionSwitch, volumeFunctionLl)
        setSwitchStatus(editorWordWrapSwitch, editorWordWrapLl)
        setSwitchStatus(terminalHorizontalScrollSwitch, terminalHorizontalScrollLl)
        setSwitchStatus(terminalLockPortraitSwitch, terminalLockPortraitLl)
        terminalHorizontalWidthMultipleLl.setOnClickListener {
            showHorizontalWidthMultipleDialog()
        }
        findViewById<CardView>(R.id.save_path).setOnClickListener {
            val intent = Intent(this, TermuxGuideActivity::class.java)
            intent.putExtra(GUIDE_EXTRA, GUIDE_CREATE_FOLDER)
            intent.putExtra(GUIDE_EXTRA_JUMP_OTHER, true)
            startActivity(intent)
        }
    }

    private fun initStatus() {
        val ztUserBean = UserSetManage.get().getZTUserBean()
        inputMethodTriggerCloseSwitch.isChecked = ztUserBean.isInputMethodTriggerClose
        styleTriggerOffSwitch.isChecked = ztUserBean.isStyleTriggerOff
        isToolShowSwitch.isChecked = ztUserBean.isToolShow
        volumeFunctionSwitch.isChecked = ztUserBean.isResetVolume
        editorWordWrapSwitch.isChecked = ztUserBean.isEditorWordWrap
        terminalHorizontalScrollSwitch.isChecked = ztUserBean.isTerminalHorizontalScroll
        terminalLockPortraitSwitch.isChecked = ztUserBean.isTerminalLockPortrait
        terminalHorizontalWidthMultipleValue.text =
            "${ztUserBean.terminalHorizontalWidthMultiple.coerceIn(1, 10)}x"
        mSettingsKeywordFunTextView.text =
            "${UUtils.getString(R.string.settings_keyword_summary1)}: " +
                "${KeyWordFunDialog.getDoubleClickString(ztUserBean.doubleClickFun)}\n" +
                "${UUtils.getString(R.string.settings_keyword_summary)}"
        mSettingsKeywordFunCardViewLayout.setOnClickListener {
            val keyWordFunDialog = KeyWordFunDialog(this)
            keyWordFunDialog.show()
            keyWordFunDialog.setOnDismissListener {
                val ztUserBean1 = UserSetManage.get().getZTUserBean()
                mSettingsKeywordFunTextView.text =
                    "${UUtils.getString(R.string.settings_keyword_summary1)}: " +
                        "${KeyWordFunDialog.getDoubleClickString(ztUserBean1.doubleClickFun)}\n" +
                        "${UUtils.getString(R.string.settings_keyword_summary)}"
            }
        }
    }

    private fun showHorizontalWidthMultipleDialog() {
        val ztUserBean = UserSetManage.get().getZTUserBean()
        val editText = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_NUMBER
            hint = "1 - 10"
            setText(ztUserBean.terminalHorizontalWidthMultiple.coerceIn(1, 10).toString())
            setSelection(text.length)
        }
        val container = FrameLayout(this).apply {
            setPadding(60, 20, 60, 0)
            addView(editText, FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ))
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.zt_terminal_horizontal_width)
            .setView(container)
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val value = editText.text.toString().toIntOrNull()?.coerceIn(1, 10) ?: return@setPositiveButton
                val bean = UserSetManage.get().getZTUserBean()
                bean.terminalHorizontalWidthMultiple = value
                UserSetManage.get().setZTUserBean(bean)
                terminalHorizontalWidthMultipleValue.text = "${value}x"
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    private fun setSwitchStatus(switchCompat: SwitchCompat, linearLayout: LinearLayout) {
        linearLayout.setOnClickListener {
            switchCompat.isChecked = !(switchCompat.isChecked)
        }
        switchCompat.setOnCheckedChangeListener { _, _ ->
            val ztUserBean = UserSetManage.get().getZTUserBean()
            when (switchCompat) {
                inputMethodTriggerCloseSwitch -> {
                    ztUserBean.isInputMethodTriggerClose = switchCompat.isChecked
                }
                styleTriggerOffSwitch -> {
                    ztUserBean.isStyleTriggerOff = switchCompat.isChecked
                }
                isToolShowSwitch -> {
                    ztUserBean.isToolShow = switchCompat.isChecked
                }
                volumeFunctionSwitch -> {
                    ztUserBean.isResetVolume = switchCompat.isChecked
                }
                editorWordWrapSwitch -> {
                    ztUserBean.isEditorWordWrap = switchCompat.isChecked
                }
                terminalHorizontalScrollSwitch -> {
                    ztUserBean.isTerminalHorizontalScroll = switchCompat.isChecked
                }
                terminalLockPortraitSwitch -> {
                    ztUserBean.isTerminalLockPortrait = switchCompat.isChecked
                }
            }
            UserSetManage.get().setZTUserBean(ztUserBean)
        }
    }
}
