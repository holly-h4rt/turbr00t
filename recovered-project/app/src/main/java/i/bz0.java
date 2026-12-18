package i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bz0 extends BroadcastReceiver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3499;

    public /* synthetic */ bz0(int i2) {
        this.f3499 = i2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        bz2 bz2Var;
        String str;
        int i2;
        String quote;
        String quote2;
        StringBuilder sb;
        String str2;
        ArrayList parcelableArrayListExtra;
        Iterator it;
        Bundle bundle;
        String str3;
        String str4;
        boolean z2 = false;
        if (this.f3499 == 0) {
            if ("com.turbr00t.idm:action_service_stopped".equals(intent.getAction())) {
                z = intent.getBooleanExtra("close_app", false);
            } else {
                if (intent.getBooleanExtra("extra_force", false) || !rz0.f13230.get()) {
                    z = true;
                }
                z = false;
            }
            if (z) {
                rz0.m9061(false);
                rz0.m9011();
                return;
            }
            return;
        }
        if (intent != null) {
            try {
                if (intent.getAction() != null) {
                    String action = intent.getAction();
                    if (action.equals("idmp.userscript.notification.CLICK") || action.equals("idmp.userscript.notification.DISMISS")) {
                        String stringExtra = intent.getStringExtra("extra_notification_id");
                        String stringExtra2 = intent.getStringExtra("extra_script_id");
                        String stringExtra3 = intent.getStringExtra("tabId");
                        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
                            return;
                        }
                        for (lz2 lz2Var : lz2.f9233) {
                            if (String.valueOf(lz2Var.f9254.getId()).equals(stringExtra3)) {
                                String str5 = stringExtra2 + "~" + stringExtra;
                                synchronized (lz2.f9210) {
                                    bz2Var = (bz2) lz2Var.f9261.get(str5);
                                    if (bz2Var != null && bz2Var.f3506 == intent.getIntExtra("notificationRevision", -1) && lz2Var.f9261.remove(str5, bz2Var)) {
                                        lz2.O(bz2Var);
                                        try {
                                            lz2Var.f9255.cancel(bz2Var.f3507);
                                        } catch (RuntimeException e) {
                                            lz2Var.m7122(stringExtra2, "GM_notification", e.getMessage());
                                        }
                                    }
                                }
                                if (lz2Var.f9250) {
                                    return;
                                }
                                n22 m7457 = n22.m7457(stringExtra);
                                if (action.equals("idmp.userscript.notification.CLICK")) {
                                    str = m7457.f9970;
                                    i2 = lz2Var.f9260.get();
                                    Locale locale = Locale.ROOT;
                                    quote = JSONObject.quote(stringExtra2);
                                    quote2 = JSONObject.quote(m7457.f9969);
                                    sb = new StringBuilder();
                                    str2 = "window.notificationClickCallback(";
                                } else {
                                    if (!bz2Var.f3502) {
                                        return;
                                    }
                                    str = m7457.f9970;
                                    i2 = lz2Var.f9260.get();
                                    Locale locale2 = Locale.ROOT;
                                    quote = JSONObject.quote(stringExtra2);
                                    quote2 = JSONObject.quote(m7457.f9969);
                                    sb = new StringBuilder();
                                    str2 = "window.notificationDoneCallback(";
                                }
                                sb.append(str2);
                                sb.append(quote);
                                sb.append(", ");
                                sb.append(quote2);
                                sb.append(")");
                                lz2Var.m7106(i2, str, sb.toString());
                                return;
                            }
                        }
                        return;
                    }
                    if (!action.equals("com.turbr00t.idm:action_userscript_download_event") || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("events")) == null) {
                        return;
                    }
                    Iterator it2 = parcelableArrayListExtra.iterator();
                    while (it2.hasNext()) {
                        Bundle bundle2 = (Bundle) it2.next();
                        String string = bundle2.getString("extra_script_id");
                        String string2 = bundle2.getString("extra_download_id");
                        String string3 = bundle2.getString("eventType");
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                            for (lz2 lz2Var2 : lz2.f9233) {
                                String str6 = string + "_" + string2;
                                zy2 zy2Var = (zy2) lz2Var2.f9257.get(str6);
                                if (!lz2Var2.f9250 && zy2Var != null) {
                                    boolean z3 = ("onload".equals(string3) || "onerror".equals(string3) || "ontimeout".equals(string3)) ? true : z2;
                                    if (z3) {
                                        lz2Var2.f9257.remove(str6, zy2Var);
                                    }
                                    if (zy2Var.f17520 && (z3 || zy2Var.f17522)) {
                                        n22 n22Var = zy2Var.f17521;
                                        String str7 = null;
                                        String string4 = "onload".equals(string3) ? bundle2.getString("finalUrl") : null;
                                        String string5 = ("onerror".equals(string3) || "ontimeout".equals(string3)) ? bundle2.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR) : null;
                                        if (("onerror".equals(string3) || "ontimeout".equals(string3)) && bundle2.containsKey("details")) {
                                            str7 = bundle2.getString("details");
                                        }
                                        long j = "onprogress".equals(string3) ? bundle2.getLong("loaded", 0L) : 0L;
                                        long j2 = "onprogress".equals(string3) ? bundle2.getLong("total", 0L) : 0L;
                                        boolean z4 = ("onprogress".equals(string3) && bundle2.getBoolean("lengthComputable", z2)) ? true : z2;
                                        String m7063 = lz2.m7063(bundle2);
                                        Locale locale3 = Locale.ROOT;
                                        String quote3 = JSONObject.quote(string);
                                        it = it2;
                                        String quote4 = JSONObject.quote(n22Var.f9969);
                                        bundle = bundle2;
                                        String quote5 = JSONObject.quote(string3);
                                        String quote6 = string4 != null ? JSONObject.quote(string4) : "null";
                                        String quote7 = string5 != null ? JSONObject.quote(string5) : "null";
                                        String quote8 = str7 != null ? JSONObject.quote(str7) : "null";
                                        str3 = string;
                                        StringBuilder sb2 = new StringBuilder();
                                        str4 = string2;
                                        sb2.append("window.__userscript_download_callback(");
                                        sb2.append(quote3);
                                        sb2.append(", ");
                                        sb2.append(quote4);
                                        sb2.append(", ");
                                        sb2.append(quote5);
                                        sb2.append(", ");
                                        sb2.append(quote6);
                                        sb2.append(", ");
                                        sb2.append(quote7);
                                        sb2.append(", ");
                                        sb2.append(quote8);
                                        sb2.append(", ");
                                        sb2.append(j);
                                        sb2.append(", ");
                                        sb2.append(j2);
                                        sb2.append(", ");
                                        sb2.append(z4);
                                        sb2.append(", ");
                                        sb2.append(m7063);
                                        sb2.append(")");
                                        lz2Var2.m7106(lz2Var2.f9260.get(), n22Var.f9970, sb2.toString());
                                        it2 = it;
                                        bundle2 = bundle;
                                        string = str3;
                                        string2 = str4;
                                        z2 = false;
                                    }
                                }
                                it = it2;
                                bundle = bundle2;
                                str3 = string;
                                str4 = string2;
                                it2 = it;
                                bundle2 = bundle;
                                string = str3;
                                string2 = str4;
                                z2 = false;
                            }
                        }
                        it2 = it2;
                        z2 = false;
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
