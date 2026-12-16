package io.github.vahuaer.zhilianhelper.xposed

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.vahuaer.zhilianhelper.xposed.helper.F1ListRefresher
import io.github.vahuaer.zhilianhelper.xposed.helper.NetworkProbe

class HookMain : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName == "com.zhaopin.social") {
            XposedBridge.log("智联 Auto: Successfully hooked Zhaopin package: ${lpparam.packageName}")
            NetworkProbe.install(lpparam.classLoader)
            F1ListRefresher.install(lpparam.classLoader)
            ZhilianHookEngine.initHook(lpparam.classLoader, lpparam.packageName, HookRuntime.MODE_LSPOSED)
        }
    }
}
