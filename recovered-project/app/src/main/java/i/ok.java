package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.app.Activity;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ok implements n9 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f10755;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f10756;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10757;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f10758;

    public /* synthetic */ ok(Object obj, Object obj2, Object obj3, int i2) {
        this.f10757 = i2;
        this.f10756 = obj;
        this.f10758 = obj2;
        this.f10755 = obj3;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f10757;
        Object obj2 = this.f10755;
        Object obj3 = this.f10758;
        Object obj4 = this.f10756;
        if (i2 == 0) {
            ((BrowserActivity) obj4).lambda$showHideElementFiltersOverlay$109((LinearLayout) obj3, (String) obj2, (Boolean) obj);
            return;
        }
        if (i2 == 1) {
            LinkedHashSet linkedHashSet = (LinkedHashSet) obj4;
            TextView textView = (TextView) obj3;
            LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
            linkedHashSet.clear();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                linkedHashSet.add(((kt2) it.next()).f8574);
            }
            idm.internet.download.manager.a.m10885(textView, linkedHashSet, linkedHashMap);
            return;
        }
        if (i2 == 2) {
            Activity activity = (Activity) obj4;
            StringBuilder sb = (StringBuilder) obj3;
            WebView webView = (WebView) obj2;
            ox0 m4567 = d43.m4567(activity);
            m4567.f10937 = (String) obj;
            d43.m4566(d43.f4112).m7590("goauthua", m4567.f10937);
            sb.setLength(0);
            sb.append(d43.m4567(activity).m7893());
            webView.getSettings().setUserAgentString(sb.toString());
            webView.reload();
            return;
        }
        if (i2 != 3) {
            UserScriptPermissionActivity userScriptPermissionActivity = (UserScriptPermissionActivity) obj4;
            k13 k13Var = (k13) obj3;
            String str = (String) obj2;
            Boolean bool = (Boolean) obj;
            ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
            if (userScriptPermissionActivity.isFinishing()) {
                return;
            }
            userScriptPermissionActivity.m10994(Boolean.TRUE.equals(bool) ? k13Var.m6441(str) : null);
            return;
        }
        UserScriptListActivity userScriptListActivity = (UserScriptListActivity) obj4;
        k13 k13Var2 = (k13) obj3;
        String str2 = (String) obj2;
        int i3 = UserScriptListActivity.f18279;
        UserScript m6441 = Boolean.TRUE.equals((Boolean) obj) ? k13Var2.m6441(str2) : null;
        if (m6441 == null || userScriptListActivity.isFinishing() || userScriptListActivity.isDestroyed()) {
            return;
        }
        userScriptListActivity.m10987(0, m6441);
    }
}
