package acr.browser.lightning.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import i.d43;
import idm.internet.download.manager.CustomThemePreviewActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BrowserLauncher extends MyAppCompatActivity {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        if (i.d43.m4567(getApplicationContext()).f11156 != false) goto L27;
     */
    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Intent intent;
        Intent intent2;
        Uri data;
        super.onCreate(bundle);
        try {
            intent = getIntent();
            if (intent == null) {
                intent = new Intent();
            } else if ((intent.getFlags() & 1048576) != 0) {
                intent.setFlags(1048576);
            } else {
                intent.setFlags(0);
            }
            intent2 = new Intent(intent);
            d43.m4472(intent2, null, false, false);
            data = intent2.getData();
        } finally {
            try {
            } finally {
            }
        }
        if (data != null) {
            if (d43.f4087.matcher(data.toString()).find()) {
                intent2.setClass(getApplicationContext(), CustomThemePreviewActivity.class);
                startActivity(intent2);
            }
        }
        String stringExtra = intent.getStringExtra("extra_data");
        Class<MainActivity> cls = MainActivity.class;
        if (!TextUtils.isEmpty(stringExtra)) {
            if (stringExtra.equals("IncognitoActivity")) {
                cls = IncognitoActivity.class;
            }
            intent.setClass(getApplicationContext(), cls).addFlags(131072).putExtra("extra_called_from_within_app", true);
            startActivity(intent);
        }
        if (!cls.equals(BrowserActivity.getCurrentBrowserClass())) {
            if (!IncognitoActivity.class.equals(BrowserActivity.getCurrentBrowserClass())) {
            }
            cls = IncognitoActivity.class;
        }
        intent.setClass(getApplicationContext(), cls).addFlags(131072).putExtra("extra_called_from_within_app", true);
        startActivity(intent);
    }
}
