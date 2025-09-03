package com.shivangi.flashfeed

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Install Splash API (correct import)
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Move to MainActivity
        startActivity(Intent(this, MainActivity::class.java))

        // Apply transition animation
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out)

        // Finish SplashActivity so user can’t return here
        finish()
    }
}
