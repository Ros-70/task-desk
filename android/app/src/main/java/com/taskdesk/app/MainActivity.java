package com.taskdesk.app;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = getBridge().getWebView();

        // The blue stretch/glow at the end of a scroll is the clearest giveaway
        // that this is a web view rather than a native list.
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        // Pinch and double-tap zoom are off in the viewport meta tag too, but a
        // WebView will still honour its own zoom controls unless told otherwise.
        webView.getSettings().setBuiltInZoomControls(false);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setSupportZoom(false);

        // Long-press on the page otherwise raises the system text-selection
        // callout over the app's own controls.
        webView.setLongClickable(false);
        webView.setHapticFeedbackEnabled(false);
    }
}
