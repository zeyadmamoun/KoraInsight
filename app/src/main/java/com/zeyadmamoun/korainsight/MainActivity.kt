package com.zeyadmamoun.korainsight

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.zeyadmamoun.korainsight.ui.navigation.KoraInsightApp
import com.zeyadmamoun.korainsight.ui.theme.KoraInsightTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        splashScreen.setOnExitAnimationListener { splashScreenView ->
            ObjectAnimator.ofFloat(
                splashScreenView.view,
                View.ALPHA,
                1f,
                0f
            ).apply {
                duration = 650L
                interpolator = DecelerateInterpolator()
                doOnEnd { splashScreenView.remove() }
            }.start()
        }

        setContent {
            KoraInsightTheme {
                KoraInsightApp()
            }
        }
    }
}