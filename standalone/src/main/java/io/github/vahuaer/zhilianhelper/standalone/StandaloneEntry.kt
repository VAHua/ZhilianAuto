package io.github.vahuaer.zhilianhelper.standalone

import de.robv.android.xposed.XposedBridge
import io.github.vahuaer.zhilianhelper.xposed.HookRuntime
import io.github.vahuaer.zhilianhelper.xposed.ZhilianHookEngine
import io.github.vahuaer.zhilianhelper.xposed.helper.F1ListRefresher
import io.github.vahuaer.zhilianhelper.xposed.helper.NetworkProbe

/**
 * Zygisk 独立版入口：由 native 在目标进程加载 DEX 后调用。
 */
object StandaloneEntry {
    @JvmStatic
    fun init(classLoader: ClassLoader, packageName: String) {
        XposedBridge.log("智联 Auto Standalone: init for $packageName")
        if (packageName != "com.zhaopin.social") return
        NetworkProbe.install(classLoader)
        F1ListRefresher.install(classLoader)
        ZhilianHookEngine.initHook(classLoader, packageName, HookRuntime.MODE_ZYGISK)
    }
}
