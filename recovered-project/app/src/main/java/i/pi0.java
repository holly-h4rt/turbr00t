package i;

import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pi0 implements Map.Entry, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f11704;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f11705;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final m81 f11706;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public pi0 f11707;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public pi0 f11708;

    public pi0(j81 j81Var, m81 m81Var) {
        this.f11705 = j81Var;
        this.f11706 = m81Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pi0) {
            pi0 pi0Var = (pi0) obj;
            if (y21.m9980(this.f11705, pi0Var.f11705) && this.f11706 == pi0Var.f11706) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11705;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11706;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f11705;
        return this.f11706.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.f11705 + ", value=" + this.f11706 + ")";
    }
}
