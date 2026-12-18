package i;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hb2 implements kb2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final al2 f6560;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f6561;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final lb2 f6562;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Bundle f6563;

    public hb2(lb2 lb2Var, z63 z63Var) {
        lb2Var.getClass();
        this.f6562 = lb2Var;
        this.f6560 = new al2(new ga(z63Var, 9));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5792() {
        if (this.f6561) {
            return;
        }
        Bundle m6742 = this.f6562.m6742("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle m5582 = gi.m5582((ut1[]) Arrays.copyOf(new ut1[0], 0));
        Bundle bundle = this.f6563;
        if (bundle != null) {
            m5582.putAll(bundle);
        }
        if (m6742 != null) {
            m5582.putAll(m6742);
        }
        this.f6563 = m5582;
        this.f6561 = true;
    }

    @Override // i.kb2
    /* renamed from: ۦۖ۫ */
    public final Bundle mo5700() {
        Bundle m5582 = gi.m5582((ut1[]) Arrays.copyOf(new ut1[0], 0));
        Bundle bundle = this.f6563;
        if (bundle != null) {
            m5582.putAll(bundle);
        }
        for (Map.Entry entry : ((ib2) this.f6560.getValue()).f7199.entrySet()) {
            String str = (String) entry.getKey();
            Bundle mo5700 = ((gt) ((eb2) entry.getValue()).f4976.f13003).mo5700();
            if (!mo5700.isEmpty()) {
                str.getClass();
                m5582.putBundle(str, mo5700);
            }
        }
        this.f6561 = false;
        return m5582;
    }
}
