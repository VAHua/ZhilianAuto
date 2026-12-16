package io.github.vahuaer.zhilianhelper.xposed.helper

/**
 * 智联招聘列表下一页刷新占位实现。
 *
 * 不同版本 Presenter 类名不同，当前通过 ScrollHelper 的滚动触发加载更多。
 */
object F1ListRefresher {
    fun install(classLoader: ClassLoader) {
        // no-op
    }

    fun triggerLoadMore(): Boolean = false
}
