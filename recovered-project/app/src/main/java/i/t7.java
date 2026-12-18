package i;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t7 implements kb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f13841;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13842;

    public t7(lb2 lb2Var) {
        this.f13842 = 1;
        this.f13841 = new LinkedHashSet();
        lb2Var.m6743("androidx.savedstate.Restarter", this);
    }

    public t7(v7 v7Var) {
        this.f13842 = 0;
        this.f13841 = v7Var;
    }

    @Override // i.kb2
    /* renamed from: ۦۖ۫ */
    public final Bundle mo5700() {
        int i2 = this.f13842;
        Object obj = this.f13841;
        if (i2 == 0) {
            Bundle bundle = new Bundle();
            ((v7) obj).getDelegate().getClass();
            return bundle;
        }
        Bundle m5582 = gi.m5582((ut1[]) Arrays.copyOf(new ut1[0], 0));
        List m6836 = lr.m6836((LinkedHashSet) obj);
        m5582.putStringArrayList("classes_to_restore", m6836 instanceof ArrayList ? (ArrayList) m6836 : new ArrayList<>(m6836));
        return m5582;
    }
}
