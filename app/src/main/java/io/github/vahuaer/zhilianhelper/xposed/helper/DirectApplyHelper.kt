package io.github.vahuaer.zhilianhelper.xposed.helper

import android.app.Activity
import de.robv.android.xposed.XposedBridge

/**
 * 智联招聘 L2 后端直投占位实现。
 *
 * 智联招聘不同版本的加好友/投递接口尚未适配，因此返回不可用，
 * 由 ZhilianHookEngine 自动回退到 UI 自动点击（立即投递 / 立即沟通）。
 */
object DirectApplyHelper {

    data class Result(val invoked: Boolean, val reason: String)

    @Volatile
    var suppressNavigation: Boolean = false

    fun apply(
        activity: Activity,
        job: AdapterDataExtractor.RawJob,
        greeting: String = "",
        onResult: (Boolean, String) -> Unit
    ): Result {
        XposedBridge.log("智联 Auto [Direct] L2 后端直投未适配，回退 UI：${job.jobTitle}")
        return Result(false, "智联招聘暂未适配 L2 直投，回退 UI")
    }

    fun clearNavigationSuppression() {
        suppressNavigation = false
    }
}
