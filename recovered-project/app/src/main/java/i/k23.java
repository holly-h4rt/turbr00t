package i;

import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.os.SystemClock;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k23 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final f23 f8137;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f8138;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final char f8139;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final CharSequence f8140;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f8141;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final CharSequence f8142;

    public k23(int i2, CharSequence charSequence, String str, char c, f23 f23Var, String str2) {
        this.f8141 = i2;
        this.f8140 = charSequence;
        this.f8142 = str;
        this.f8139 = c;
        this.f8137 = f23Var;
        this.f8138 = str2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6464(LightningView lightningView) {
        final lz2 userScriptAPI;
        final int i2;
        final String m7099;
        String str;
        f23 f23Var;
        int i3 = this.f8141;
        if (i3 == 0 && (f23Var = this.f8137) != null) {
            try {
                q01 q01Var = f23Var.f5351;
                String str2 = f23Var.f5353;
                String str3 = f23Var.f5352;
                lz2 lz2Var = (lz2) q01Var;
                lz2Var.getClass();
                n22 m7457 = n22.m7457(str3);
                String str4 = m7457.f9970;
                int i4 = lz2Var.f9260.get();
                Locale locale = Locale.ROOT;
                lz2Var.m7106(i4, str4, vs1.m9730("window.menuClickCallback(", JSONObject.quote(str2), ", ", JSONObject.quote(m7457.f9969), ")"));
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (i3 != 2 || this.f8138 == null || (userScriptAPI = lightningView.getUserScriptAPI()) == null) {
            return;
        }
        final String str5 = this.f8138;
        if (userScriptAPI.f9250) {
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        ConcurrentHashMap concurrentHashMap = userScriptAPI.f9272;
        concurrentHashMap.values().removeIf(new Predicate() { // from class: i.jy2
            /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return (((Long) obj).longValue() > uptimeMillis ? 1 : (((Long) obj).longValue() == uptimeMillis ? 0 : -1)) >>> 31;
            }
        });
        concurrentHashMap.put(str5, Long.valueOf(uptimeMillis + 30000));
        final String m4429 = d43.m4429(userScriptAPI.f9254.getThreadSafeUrl());
        synchronized (userScriptAPI.f9238) {
            i2 = userScriptAPI.f9260.get();
            m7099 = userScriptAPI.m7099(i2);
            if (userScriptAPI.f9236) {
                str = null;
                az2 az2Var = m7099 != null ? (az2) userScriptAPI.f9237.get(m7099) : null;
                if (az2Var != null && az2Var.f2929 == i2) {
                    str = az2Var.f2927;
                }
            } else {
                str = userScriptAPI.f9262;
            }
        }
        if (str != null && lz2.m7083(m4429, str)) {
            final boolean isIncognito = userScriptAPI.f9254.isIncognito();
            lz2.f9224.execute(new Runnable() { // from class: i.sy2
                @Override // java.lang.Runnable
                public final void run() {
                    lz2 lz2Var2 = lz2.this;
                    String str6 = str5;
                    String str7 = m4429;
                    boolean z = isIncognito;
                    int i5 = i2;
                    String str8 = m7099;
                    try {
                        g13 m6450 = k13.m6389(lz2Var2.f9252).m6450(str6, str7, z);
                        if (m6450 == null) {
                            String m7114 = lz2Var2.m7114(R.string.userscript_run_not_on_page, new Object[0]);
                            lz2Var2.m7122(str6, UserScript.RUN_AT_CONTEXT_MENU, m7114);
                            Long l = (Long) lz2Var2.f9272.remove(str6);
                            if (l == null || SystemClock.uptimeMillis() > l.longValue()) {
                                return;
                            }
                            lz2Var2.m7130(str6, m7114);
                            return;
                        }
                        if (lz2Var2.f9250 || i5 != lz2Var2.f9260.get()) {
                            return;
                        }
                        String m7094 = lz2Var2.m7094(m6450);
                        if (m7094.isEmpty()) {
                            return;
                        }
                        if (str8 != null) {
                            lz2Var2.m7106(i5, str8, m7094);
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        Context context = lz2Var2.f9252;
                        String str9 = lz2Var2.f9251;
                        String m8955 = rz0.m8955(context, "userscript/polyfills.js");
                        sb.append(m8955 == null ? null : m8955.replace("INTERNAL_WEB_RESOURCE_RELAY_SCRIPT_ID", str9));
                        sb.append("\n");
                        sb.append(m7094);
                        lz2Var2.m7104(i5, sb.toString());
                    } catch (Throwable th2) {
                        String message = th2.getMessage();
                        lz2Var2.m7122(str6, UserScript.RUN_AT_CONTEXT_MENU, message);
                        Long l2 = (Long) lz2Var2.f9272.remove(str6);
                        if (l2 == null || SystemClock.uptimeMillis() > l2.longValue()) {
                            return;
                        }
                        lz2Var2.m7130(str6, message);
                    }
                }
            });
            return;
        }
        String m7114 = userScriptAPI.m7114(R.string.userscript_run_page_loading, new Object[0]);
        userScriptAPI.m7122(str5, UserScript.RUN_AT_CONTEXT_MENU, m7114);
        Long l = (Long) userScriptAPI.f9272.remove(str5);
        if (l == null || SystemClock.uptimeMillis() > l.longValue()) {
            return;
        }
        userScriptAPI.m7130(str5, m7114);
    }
}
