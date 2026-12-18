package i;

import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vf2 implements Map.Entry, Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Comparable f15234;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f15235;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ uf2 f15236;

    public vf2(uf2 uf2Var, Comparable comparable, Object obj) {
        this.f15236 = uf2Var;
        this.f15234 = comparable;
        this.f15235 = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f15234.compareTo(((vf2) obj).f15234);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Comparable comparable = this.f15234;
            if (comparable == null ? key == null : comparable.equals(key)) {
                Object obj2 = this.f15235;
                Object value = entry.getValue();
                if (obj2 == null ? value == null : obj2.equals(value)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f15234;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15235;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f15234;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f15235;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f15236.m9485();
        Object obj2 = this.f15235;
        this.f15235 = obj;
        return obj2;
    }

    public final String toString() {
        return this.f15234 + "=" + this.f15235;
    }
}
