package com.boothpos.app;

import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 행사 중에 화면이 꺼지지 않게 해요
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        // 뒤로가기를 눌러도 앱이 꺼지지 않고 한 단계만 뒤로 가요
        //  1) 포스 화면이 처리 (열린 창 닫기, 판매 탭으로) → window.__appBack()
        //  2) 처리할 게 없으면 이전 페이지로 (카드 뽑기·관리 사이트 → 포스)
        //  3) 더 갈 데가 없으면 아무것도 안 해요 (앱을 끄지 않아요)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (getBridge() == null) return;
                final WebView wv = getBridge().getWebView();
                if (wv == null) return;
                wv.evaluateJavascript("(window.__appBack && window.__appBack()) ? '1' : '0'", value -> {
                    if (!"\"1\"".equals(value) && wv.canGoBack()) wv.goBack();
                });
            }
        });
    }
}
