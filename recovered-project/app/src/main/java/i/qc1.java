package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import java.util.AbstractCollection;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class qc1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12227;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f12228;

    public /* synthetic */ qc1(MainActivity mainActivity, int i2) {
        this.f12227 = i2;
        this.f12228 = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent addFlags;
        int i2;
        MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog;
        int i3 = this.f12227;
        MainActivity mainActivity = this.f12228;
        switch (i3) {
            case 0:
                int i4 = MainActivity.f17890;
                mainActivity.m10782(true, false);
                return;
            case 1:
                int i5 = MainActivity.f17890;
                d43.m4282(mainActivity.getApplicationContext());
                return;
            case 2:
                int i6 = MainActivity.f17890;
                d43.m4395(mainActivity, "&referrer=utm_source%3D1DM%26utm_medium%3D1DM%2520nav%26utm_campaign%3DNav");
                return;
            case 3:
                mainActivity.f17908.m11201(true);
                return;
            case 4:
                int i7 = MainActivity.f17890;
                addFlags = new Intent(mainActivity.getApplicationContext(), (Class<?>) rz0.m8960(mainActivity.getApplicationContext(), true)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072);
                i2 = R.styleable.AppCompatTheme_windowFixedHeightMajor;
                break;
            case 5:
                mainActivity.f17908.m11201(false);
                DownloadInfo userAgent = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 7, false)).setUserAgent("");
                userAgent.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(d43.m4561(mainActivity.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
                mainActivity.m10799(userAgent, new AtomicBoolean(false), null, null);
                return;
            case 6:
                mainActivity.f17908.m11201(false);
                String m4667 = d43.m4667(mainActivity.getApplicationContext(), null);
                boolean m7973 = d43.m4561(mainActivity.getApplicationContext(), false).m7973();
                if (d43.m4749(m4667)) {
                    DownloadInfo userAgent2 = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 7, false)).setUserAgent("");
                    userAgent2.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(m7973).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
                    mainActivity.m10799(userAgent2, new AtomicBoolean(false), mainActivity.getString(com.turbr00t.idm.R.string.title_error) + ": " + mainActivity.getString(com.turbr00t.idm.R.string.err_invalid_url), null);
                    return;
                }
                boolean m4754 = d43.m4754(m4667);
                if (d43.m4574(m4667) == va3.MEGA_FOLDER || m4754) {
                    fc0 fc0Var = new fc0(mainActivity, m4667, m7973, mainActivity);
                    fc0Var.f5500 = m4754;
                    fc0Var.m5342();
                    return;
                }
                if (d43.m4698(m4667)) {
                    multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(m4667, va3.TUMBLR, m7973, mainActivity);
                } else {
                    if (!d43.m4205(m4667)) {
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AbstractCollection m4603 = d43.m4603(m4667, false, false, true, atomicBoolean);
                        if (m4603.size() > 1) {
                            new r11(mainActivity, mainActivity, mainActivity, 2, null, m4603, null, null, false, mainActivity.getString(com.turbr00t.idm.R.string.importing), mainActivity.getString(com.turbr00t.idm.R.string.action_import) + "!", com.turbr00t.idm.R.string.action_import, new hd1(mainActivity, 5)).execute();
                            return;
                        }
                        if (!atomicBoolean.get() && m4603.size() > 0) {
                            m4667 = (String) m4603.iterator().next();
                        }
                        DownloadInfo userAgent3 = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 7, false)).setUserAgent("");
                        userAgent3.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setUri(m4667).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(m7973).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
                        mainActivity.m10799(userAgent3, new AtomicBoolean(true), null, null);
                        return;
                    }
                    multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(m4667, va3.TWITTER, m7973, mainActivity);
                }
                multiPostSocialMediaDownloadDialog.load(mainActivity);
                return;
            case 7:
                mainActivity.f17908.m11201(false);
                try {
                    mainActivity.startActivityForResult(new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", R.styleable.AppCompatTheme_tooltipForegroundColor).putExtra("path", d43.m4541()), R.styleable.AppCompatTheme_tooltipForegroundColor);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 8:
                int i8 = MainActivity.f17890;
                d43.m4395(mainActivity.getApplicationContext(), "&referrer=utm_source%3D1DM%26utm_medium%3D1DM%2520nav%26utm_campaign%3DNav");
                return;
            case 9:
                int i9 = MainActivity.f17890;
                mainActivity.startActivityForResult(new Intent(mainActivity.getApplicationContext(), (Class<?>) IDMSettingsActivity.class), R.styleable.AppCompatTheme_windowFixedWidthMajor);
                mainActivity.f17904.postDelayed(new mc1(mainActivity, 4), 100L);
                return;
            case 10:
                int i10 = MainActivity.f17890;
                addFlags = new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", R.styleable.AppCompatTheme_tooltipForegroundColor);
                i2 = 145;
                break;
            default:
                int i11 = MainActivity.f17890;
                try {
                    d43.m4240(mainActivity, new Intent("android.intent.action.VIEW", Uri.parse("https://www.apps2sd.info/idmp/faq?id=2")));
                    return;
                } catch (Throwable th) {
                    d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                    return;
                }
        }
        mainActivity.startActivityForResult(addFlags, i2);
    }
}
