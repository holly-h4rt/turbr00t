package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v11 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f14948;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f14949;

    public v11(int i2, Object obj) {
        this.f14949 = i2;
        this.f14948 = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v11) {
            v11 v11Var = (v11) obj;
            if (this.f14949 == v11Var.f14949 && y21.m9980(this.f14948, v11Var.f14948)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f14949) * 31;
        Object obj = this.f14948;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f14949 + ", value=" + this.f14948 + ')';
    }
}
