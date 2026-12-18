package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.hu0;
import i.j8;
import i.o01;
import i.rz0;
import i.v7;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class NotificationOptOutActivity extends v7 implements o01 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f17969 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Boolean f17970;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public volatile boolean f17971 = false;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final IntentFilter f17973 = new IntentFilter("com.turbr00t.idm:action_check_app_running_state");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final j8 f17972 = new j8(this, 8);

    @Override // i.o01
    public final boolean isDarkTheme() {
        Boolean bool = this.f17970;
        if (bool == null) {
            bool = Boolean.valueOf(d43.m4567(this).m7921());
            this.f17970 = bool;
        }
        return bool.booleanValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        if (isDarkTheme()) {
            setTheme(R.style.DialogDark);
        }
        super.onCreate(bundle);
        this.f17971 = false;
        if (rz0.f13213.get() <= 0) {
            this.f17973.addAction("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND");
            this.f17973.addAction("android.intent.action.MEDIA_MOUNTED");
            this.f17973.addAction("android.intent.action.MEDIA_REMOVED");
            this.f17973.addAction("android.intent.action.MEDIA_EJECT");
            this.f17973.addAction("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED");
            this.f17973.addAction("com.turbr00t.idm:ACTION_SAF_PERMISSION_CHANGED");
            this.f17973.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            this.f17973.addAction("android.intent.action.MEDIA_UNMOUNTED");
            d43.m4734(this, this.f17972, this.f17973);
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_started"));
            }
            d43.m4752(getApplicationContext());
        }
        setTitle("");
        d43.m4474(System.currentTimeMillis());
        Intent intent = getIntent();
        if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra("notification_code");
                String stringExtra2 = intent.getStringExtra("notification_name");
                if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
                    d43.m4315(this, getString(R.string.invalid_request), 1);
                } else {
                    if (!PreferenceManager.getDefaultSharedPreferences(getApplicationContext()).getBoolean("noo_" + stringExtra, false)) {
                        new ei1(this).title(R.string.confirm).cancelable(false).content(d43.m4451(this, R.string.q_opt_out_x_notification, stringExtra2, stringExtra2)).positiveText(TextUtils.concat(getString(R.string.yes), ", ", getString(R.string.opt_out))).negativeText(R.string.action_cancel).onPositive(new hu0(22, this, stringExtra)).dismissListener(new i.i(this, 8)).show();
                        return;
                    }
                    d43.m4244(this, getString(R.string.success_action), 1);
                }
            } catch (Throwable th) {
                d43.m4315(this, th.getMessage(), 1);
                finish();
                return;
            }
        }
        finish();
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f17971 = true;
        super.onDestroy();
        try {
            unregisterReceiver(this.f17972);
        } catch (Throwable unused) {
        }
        if (rz0.f13213.get() > 0 || rz0.f13206) {
            return;
        }
        try {
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_stopped"));
            }
        } catch (Exception unused2) {
        }
    }
}
