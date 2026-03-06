package com.example.launcherapp

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.os.Bundle

class MainActivity : Activity() {

    private val smartTubePackage = "org.smarttube.stable"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        launchSmartTubeIfNeeded()
    }

    private fun launchSmartTubeIfNeeded() {

        val am = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

        val running = am.runningAppProcesses?.any {
            it.processName == smartTubePackage
        } ?: false

        if (!running) {
            val intent = packageManager.getLaunchIntentForPackage(smartTubePackage)
            intent?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        }

        finish()
    }
}

