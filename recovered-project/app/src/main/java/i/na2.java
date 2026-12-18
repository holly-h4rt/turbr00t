package i;

import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class na2 implements Map.Entry {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f10161;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final va1 f10162;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public na2 f10163;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public na2 f10164;

    public na2(Object obj, va1 va1Var) {
        this.f10161 = obj;
        this.f10162 = va1Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof na2) {
                na2 na2Var = (na2) obj;
                if (!this.f10161.equals(na2Var.f10161) || !this.f10162.equals(na2Var.f10162)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10161;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10162;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f10162.hashCode() ^ this.f10161.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f10161 + "=" + this.f10162;
    }
}
