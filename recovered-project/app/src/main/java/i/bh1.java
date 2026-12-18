package i;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bh1 implements Map.Entry, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dh1 f3265;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f3266;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f3267;

    public bh1(dh1 dh1Var, int i2) {
        dh1Var.getClass();
        this.f3265 = dh1Var;
        this.f3266 = i2;
        this.f3267 = dh1Var.f4468;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (y21.m9980(entry.getKey(), getKey()) && y21.m9980(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m3790();
        return this.f3265.f4460[this.f3266];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m3790();
        Object[] objArr = this.f3265.f4461;
        objArr.getClass();
        return objArr[this.f3266];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m3790();
        dh1 dh1Var = this.f3265;
        dh1Var.m4845();
        Object[] objArr = dh1Var.f4461;
        if (objArr == null) {
            int length = dh1Var.f4460.length;
            if (length < 0) {
                jk.m6316("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            dh1Var.f4461 = objArr;
        }
        int i2 = this.f3266;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3790() {
        if (this.f3265.f4468 != this.f3267) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }
}
