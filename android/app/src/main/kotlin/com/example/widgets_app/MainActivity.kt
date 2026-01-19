package com.example.widgets_app

import io.flutter.embedding.android.FlutterActivity

import android.os.Bundle
import android.view.WindowManager
import android.graphics.Color

class MainActivity: FlutterActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )
        window.navigationBarColor = Color.TRANSPARENT
    }
}
