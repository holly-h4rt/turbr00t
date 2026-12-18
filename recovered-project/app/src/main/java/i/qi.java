package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.fragment.PrivacySettingsFragment;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.Pair;
import idm.internet.download.manager.MainActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class qi implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f12324;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12325;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f12326;

    public /* synthetic */ qi(int i2, Object obj, Object obj2) {
        this.f12325 = i2;
        this.f12324 = obj;
        this.f12326 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        String str;
        n9 n9Var;
        int i2 = this.f12325;
        Object obj2 = this.f12326;
        Object obj3 = this.f12324;
        mi1 mi1Var = null;
        switch (i2) {
            case 0:
                ((BrowserActivity) obj3).lambda$connectVpn$141((pi) obj2, (Boolean) obj);
                return;
            case 1:
                ((BrowserPresenter) obj3).lambda$onNewIntent$3((Context) obj2, (Intent) obj);
                return;
            case 2:
                ((Runnable[]) obj3)[0].run();
                n9Var = (n9) obj2;
                str = (String) obj;
                break;
            case 3:
                Activity activity = (Activity) obj3;
                String str2 = (String) obj2;
                try {
                    WeakReference weakReference = (WeakReference) mi1.f9641.m10248(activity.getClass());
                    if (weakReference != null) {
                        mi1Var = (mi1) weakReference.get();
                    }
                } catch (Throwable unused) {
                }
                if (mi1Var != null) {
                    try {
                        mi1Var.dismiss();
                    } catch (Throwable unused2) {
                    }
                }
                activity.startActivityForResult(new Intent(activity, (Class<?>) rz0.m8960(activity, true)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(Uri.parse(str2)), R.styleable.AppCompatTheme_windowFixedHeightMajor);
                return;
            case 4:
                Integer num = (Integer) obj;
                ox0 m4567 = d43.m4567((Activity) obj3);
                m4567.f11229 = num.intValue();
                d43.m4566(d43.f4112).m7594(m4567.f11229, "text_size");
                n9Var = (n9) obj2;
                str = num;
                break;
            case 5:
                JSInterface.lambda$showStartPageNewsPreview$26((LightningView) obj3, (String) obj2, (Pair) obj);
                return;
            case 6:
                ((JSInterface) obj3).lambda$showPreview$15((String) obj2, (Pair) obj);
                return;
            case 7:
                MainActivity mainActivity = (MainActivity) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                int i3 = MainActivity.f17890;
                if (d43.m4749(str4)) {
                    return;
                }
                DownloadInfo userAgent = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 7, false)).setUserAgent("");
                userAgent.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setUri(str4).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(d43.m4561(mainActivity.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
                mainActivity.m10799(userAgent, new AtomicBoolean(true), null, str3);
                return;
            case 8:
                ((PageResourceListActivity) obj3).lambda$showMenu$19((ai) obj2, (Pair) obj);
                return;
            case 9:
                PrivacySettingsFragment.lambda$onPreferenceClick$0((Context) obj3, (String) obj2, (String) obj);
                return;
            default:
                k13 k13Var = (k13) obj3;
                g13 g13Var = (g13) obj2;
                Throwable th = (Throwable) obj;
                String str5 = g13Var.f5877;
                k13Var.m6457(g13Var.f5878, th == null ? k13Var.f8109.getString(com.turbr00t.idm.R.string.some_error_occurred) : th.getMessage());
                return;
        }
        n9Var.mo1159(str);
    }
}
