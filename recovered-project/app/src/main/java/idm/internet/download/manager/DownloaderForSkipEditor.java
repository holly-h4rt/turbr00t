package idm.internet.download.manager;

import acr.browser.lightning.app.BrowserApp;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.c01;
import i.d43;
import i.j8;
import i.o01;
import i.rz0;
import i.w3;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DownloaderForSkipEditor extends Activity implements c01, o01 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public volatile boolean f17731 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f17732 = new AtomicBoolean(false);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final j8 f17733 = new j8(this, 4);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Boolean f17734;

    @Override // i.c01
    public final void close() {
        finish();
    }

    @Override // i.c01
    public final Activity getActivity2() {
        return this;
    }

    @Override // i.c01
    public final View getAnchorView() {
        return findViewById(R.id.content);
    }

    @Override // i.c01
    public final View getDecorView() {
        return getWindow().getDecorView();
    }

    @Override // i.c01
    public final View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public final Fragment getFragment() {
        return null;
    }

    @Override // i.c01
    public final boolean isActivityDestroyed() {
        return this.f17731;
    }

    @Override // i.c01, i.o01
    public final boolean isDarkTheme() {
        Boolean bool = this.f17734;
        if (bool == null) {
            bool = Boolean.valueOf(d43.m4567(this).m7921());
            this.f17734 = bool;
        }
        return bool.booleanValue();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 122) {
            new w3(this, this, 4).execute();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (this.f17732.get()) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ?? r2;
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        if (isDarkTheme()) {
            setTheme(com.turbr00t.idm.R.style.DialogDark);
        }
        super.onCreate(bundle);
        this.f17731 = false;
        if (rz0.f13213.get() <= 0) {
            IntentFilter intentFilter = new IntentFilter("com.turbr00t.idm:action_check_app_running_state");
            intentFilter.addAction("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addAction("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED");
            intentFilter.addAction("com.turbr00t.idm:ACTION_SAF_PERMISSION_CHANGED");
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            d43.m4734(this, this.f17733, intentFilter);
            if (rz0.m9012(getApplicationContext())) {
                r2 = "com.turbr00t.idm:action_main_app_started";
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_started"));
            }
            d43.m4752(getApplicationContext());
        }
        setTitle("");
        d43.m4474(System.currentTimeMillis());
        Intent intent = getIntent();
        try {
            if (intent == null) {
                throw new Exception(getString(com.turbr00t.idm.R.string.some_error_occurred));
            }
            try {
                DownloadInfo downloadInfo = (DownloadInfo) intent.getParcelableExtra("extra_download_info");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_thread_infos");
                if (downloadInfo == null) {
                    throw new Exception(getString(com.turbr00t.idm.R.string.some_error_occurred));
                }
                a.m10893(this, intent.getBooleanExtra("extra_download_link_exists", false), downloadInfo, parcelableArrayListExtra, intent.getBooleanExtra("extra_file_exists", false), false, false, intent.getBooleanExtra("extra_download_file", false), true, null, false, true);
            } catch (Throwable th) {
                th = th;
                r2 = this;
                Throwable th2 = th;
                if (d43.m4567(r2.getApplicationContext()).m7982(true)) {
                    d43.m4535(r2.getApplicationContext(), 200L);
                }
                d43.m4315(r2, th2.getMessage(), 1);
                r2.finish();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.f17731 = true;
        super.onDestroy();
        try {
            unregisterReceiver(this.f17733);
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

    @Override // i.c01
    public final void setDisableBackPress(boolean z) {
        this.f17732.set(z);
    }
}
