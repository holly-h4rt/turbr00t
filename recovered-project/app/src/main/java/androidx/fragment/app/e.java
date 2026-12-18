package androidx.fragment.app;

import android.view.View;
import i.f30;
import i.jk;
import i.sn;
import java.util.LinkedHashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final sn f1152;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final z f1153;

    public e(z zVar, sn snVar) {
        this.f1153 = zVar;
        this.f1152 = snVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2296() {
        z zVar = this.f1153;
        View view = zVar.f1204.mView;
        view.getClass();
        int i2 = 4;
        if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
            int visibility = view.getVisibility();
            if (visibility == 0) {
                i2 = 2;
            } else if (visibility != 4) {
                if (visibility != 8) {
                    jk.m6316(f30.m5276(visibility, "Unknown visibility "));
                    return false;
                }
                i2 = 3;
            }
        }
        int i3 = zVar.f1203;
        return i2 == i3 || !(i2 == 2 || i3 == 2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2297() {
        z zVar = this.f1153;
        LinkedHashSet linkedHashSet = zVar.f1197;
        if (linkedHashSet.remove(this.f1152) && linkedHashSet.isEmpty()) {
            zVar.m2346();
        }
    }
}
