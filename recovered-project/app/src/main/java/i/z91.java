package i;

import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z91 implements Map.Entry {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public z91 f17202;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Object f17203;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f17204;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public z91 f17205;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public z91 f17206;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public z91 f17207;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public z91 f17208;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Object f17209;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f17210;

    public z91(boolean z) {
        this.f17203 = null;
        this.f17204 = z;
        this.f17202 = this;
        this.f17207 = this;
    }

    public z91(boolean z, z91 z91Var, Object obj, z91 z91Var2, z91 z91Var3) {
        this.f17205 = z91Var;
        this.f17203 = obj;
        this.f17204 = z;
        this.f17210 = 1;
        this.f17207 = z91Var2;
        this.f17202 = z91Var3;
        z91Var3.f17207 = this;
        z91Var2.f17202 = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f17203;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f17209;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f17203;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f17209;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f17203;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f17209;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f17204) {
            jk.m6313("value == null");
            return null;
        }
        Object obj2 = this.f17209;
        this.f17209 = obj;
        return obj2;
    }

    public final String toString() {
        return this.f17203 + "=" + this.f17209;
    }
}
