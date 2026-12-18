package i;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final lb2 f9543;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final nb2 f9544;

    public mb2(nb2 nb2Var) {
        this.f9544 = nb2Var;
        this.f9543 = new lb2(nb2Var);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7207(Bundle bundle) {
        nb2 nb2Var = this.f9544;
        Bundle m5582 = gi.m5582((ut1[]) Arrays.copyOf(new ut1[0], 0));
        Bundle bundle2 = nb2Var.f10186;
        if (bundle2 != null) {
            m5582.putAll(bundle2);
        }
        synchronized (nb2Var.f10192) {
            for (Map.Entry entry : nb2Var.f10187.entrySet()) {
                String str = (String) entry.getKey();
                Bundle mo5700 = ((kb2) entry.getValue()).mo5700();
                str.getClass();
                mo5700.getClass();
                m5582.putBundle(str, mo5700);
            }
        }
        if (m5582.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", m5582);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7208(Bundle bundle) {
        nb2 nb2Var = this.f9544;
        ob2 ob2Var = nb2Var.f10191;
        if (!nb2Var.f10185) {
            nb2Var.m7526();
        }
        if (((n81) ob2Var.getLifecycle()).f10101.compareTo(d81.f4275) >= 0) {
            ao1.m3527(((n81) ob2Var.getLifecycle()).f10101, "performRestore cannot be called when owner is ");
        } else if (nb2Var.f10188) {
            jk.m6318("SavedStateRegistry was already restored.");
        } else {
            nb2Var.f10186 = (bundle == null || !bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) ? null : ji.m6267(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            nb2Var.f10188 = true;
        }
    }
}
