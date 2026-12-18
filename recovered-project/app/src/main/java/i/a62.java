package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a62 implements Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Throwable f2559;

    public a62(Throwable th) {
        th.getClass();
        this.f2559 = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a62) {
            if (y21.m9980(this.f2559, ((a62) obj).f2559)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2559.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f2559 + ')';
    }
}
