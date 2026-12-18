package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import android.app.Activity;
import android.content.DialogInterface;
import android.webkit.WebView;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.NotificationOptOutActivity;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class i implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6945;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6946;

    public /* synthetic */ i(Object obj, int i2) {
        this.f6945 = i2;
        this.f6946 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f6945;
        Object obj = this.f6946;
        switch (i2) {
            case 0:
                ((r) obj).m8756(dialogInterface);
                return;
            case 1:
                ((AdblockerSourceManagementActivity.InitData) obj).lambda$onError$0(dialogInterface);
                return;
            case 2:
                ((ke) obj).run();
                return;
            case 3:
                ((Runnable) obj).run();
                return;
            case 4:
                WebView webView = (WebView) obj;
                try {
                    webView.stopLoading();
                    webView.onPause();
                    webView.clearHistory();
                    webView.setVisibility(8);
                    webView.removeAllViews();
                    webView.destroyDrawingCache();
                    webView.destroy();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 5:
                ((HashMap) obj).clear();
                return;
            case 6:
                idm.internet.download.manager.a.f18045.remove((Activity) obj);
                return;
            case 7:
                ((MainActivity) obj).f17910 = null;
                return;
            case 8:
                int i3 = NotificationOptOutActivity.f17969;
                ((NotificationOptOutActivity) obj).finish();
                return;
            default:
                int i4 = UserScriptListActivity.f18279;
                ((UserScriptListActivity) obj).refreshData();
                return;
        }
    }
}
