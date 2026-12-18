package i;

import acr.browser.lightning.activity.DisableIncognitoActivityLauncher;
import acr.browser.lightning.activity.DisableMainActivityLauncher;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.app.BrowserApp;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y7 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16613;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Context f16614;

    public /* synthetic */ y7(Context context, int i2) {
        this.f16613 = i2;
        this.f16614 = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e4, code lost:
    
        if (r3 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fb1 fb1Var;
        Object obj;
        Context context;
        int i2 = this.f16613;
        Context context2 = this.f16614;
        try {
            switch (i2) {
                case 0:
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 33) {
                        ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                        if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                            if (i3 < 33) {
                                fb1Var = b8.f3060;
                                break;
                            } else {
                                ca caVar = b8.f3056;
                                caVar.getClass();
                                w9 w9Var = new w9(caVar);
                                while (true) {
                                    if (w9Var.hasNext()) {
                                        b8 b8Var = (b8) ((WeakReference) w9Var.next()).get();
                                        if (b8Var != null && (context = ((n8) b8Var).f10057) != null) {
                                            obj = context.getSystemService("locale");
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                if (obj != null) {
                                    fb1Var = new fb1(new gb1(c1.m3890(obj)));
                                    if (fb1Var.f5483.f6089.isEmpty()) {
                                        String m5043 = e10.m5043(context2);
                                        Object systemService = context2.getSystemService("locale");
                                        if (systemService != null) {
                                            c1.m3888(systemService, LocaleList.forLanguageTags(m5043));
                                        }
                                    }
                                    context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                                }
                                fb1Var = fb1.f5482;
                                if (fb1Var.f5483.f6089.isEmpty()) {
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                        }
                    }
                    b8.f3055 = true;
                    return;
                case 1:
                    try {
                        synchronized (t8.class) {
                            t8.m9248(context2.getApplicationContext(), true);
                        }
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                case 2:
                    t8.m9249(context2);
                    return;
                case 3:
                    BrowserApp.init(context2);
                    return;
                case 4:
                    BrowserApp.lambda$initApp$1(context2);
                    return;
                case 5:
                    DisableIncognitoActivityLauncher.m425(context2);
                    return;
                case 6:
                    DisableMainActivityLauncher.m426(context2);
                    return;
                case 7:
                case 9:
                case 13:
                case 19:
                    d43.m4632(context2, true, false);
                    return;
                case 8:
                case 10:
                case 12:
                case 14:
                case 20:
                    d43.m4461(context2);
                    return;
                case 11:
                    t8.m9250(context2);
                    return;
                case 15:
                    PasswordManagerActivity.clearExpiredPasswordClipboard(context2);
                    return;
                case 16:
                    new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new y7(context2, 17));
                    return;
                case 17:
                    b23.m3647(context2, new x8(1), b23.f2964, false);
                    return;
                case 18:
                    mz.m7342(context2).m7368();
                    return;
                default:
                    int i4 = UserScriptListActivity.f18279;
                    ox0 m4567 = d43.m4567(context2);
                    boolean z = m4567.f11177;
                    m4567.f11177 = z;
                    d43.m4566(d43.f4112).m7591("us_auto_update", z);
                    return;
            }
        } catch (Throwable th) {
            d43.m4315(context2, th.getMessage(), 1);
        }
    }
}
