package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ut1 implements Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f14851;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f14852;

    public ut1(Object obj, Object obj2) {
        this.f14851 = obj;
        this.f14852 = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ut1) {
            ut1 ut1Var = (ut1) obj;
            if (y21.m9980(this.f14851, ut1Var.f14851) && y21.m9980(this.f14852, ut1Var.f14852)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f14851;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f14852;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f14851 + ", " + this.f14852 + ')';
    }
}
