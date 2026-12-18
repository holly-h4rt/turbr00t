package j$.time.format;

import i.ab2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l implements f {
    public final String a;

    public l(String str) {
        this.a = str;
    }

    @Override // j$.time.format.f
    public final boolean r(p pVar, StringBuilder sb) {
        sb.append(this.a);
        return true;
    }

    public final String toString() {
        return ab2.AnonymousClass0.m("'", this.a.replace("'", "''"), "'");
    }
}
