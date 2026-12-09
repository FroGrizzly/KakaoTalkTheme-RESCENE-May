package com.kakao.talk.theme.rescenemay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("kakaotalk://settings/theme"));
            startActivity(intent);
        } catch (Exception ignored) {
        }
        finish();
    }
}
