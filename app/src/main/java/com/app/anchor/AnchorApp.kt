package com.app.anchor

import android.app.Application

class AnchorApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppGraph.provide(this)
    }
}
