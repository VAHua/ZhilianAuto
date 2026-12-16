package io.github.vahuaer.zhilianhelper

import android.app.Application
import io.github.vahuaer.zhilianhelper.data.AppDatabase

class ZhilianApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate() {
        super.onCreate()
        INSTANCE = this
    }

    companion object {
        private var INSTANCE: ZhilianApplication? = null
        fun getInstance(): ZhilianApplication = INSTANCE!!
    }
}
