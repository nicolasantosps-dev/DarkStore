package com.darkstore.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;
public class MainActivity extends Activity {
@Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xff090909);getWindow().setNavigationBarColor(0xff090909);WebView w=new WebView(this);w.setBackgroundColor(0xff090909);w.getSettings().setJavaScriptEnabled(true);setContentView(w);w.loadUrl("file:///android_asset/index.html");}
}