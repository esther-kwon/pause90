package com.esther.pause90

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ 시스템바(상단/하단) 영역을 고려해 레이아웃을 안전하게 맞춤
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // ✅ 상태바/네비게이션바를 투명하게 (콘텐츠가 인셋 padding으로 밀리도록 처리)
        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT

        // ✅ (추가) 밝은 배경에서 상태바 아이콘(시계/배터리)을 어두운 색으로 표시
        // - 배경이 흰색/밝은 회색일 때 시인성 확보
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        // ✅ WebView 생성
        webView = WebView(this)

        // ✅ 상태바/네비게이션바 만큼 padding 자동 적용 (minSdk 26 OK)
        ViewCompat.setOnApplyWindowInsetsListener(webView) { v, insets ->
            val sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sysBars.left, sysBars.top, sysBars.right, sysBars.bottom)
            insets
        }

        // ✅ 화면에 WebView 붙이기
        setContentView(
            webView,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )

        // ✅ WebView 기본 설정
        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        // ✅ (권장) 보안 최소 설정
        webView.settings.allowFileAccess = false
        webView.settings.allowContentAccess = false

        // ✅ 로드할 주소
        webView.loadUrl("https://pause-90-59604436624.us-west1.run.app")

        // ✅ 뒤로가기(제스처 포함) 안정 처리
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    finish()
                }
            }
        })
    }
}