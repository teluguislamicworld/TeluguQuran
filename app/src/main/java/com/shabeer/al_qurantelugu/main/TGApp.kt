package com.shabeer.al_qurantelugu.main

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TGApp : Application(){
    override fun onCreate() {
        super.onCreate()
    }
}