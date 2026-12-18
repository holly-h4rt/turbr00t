package i;

import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y9 implements Iterator, Map.Entry {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f16641;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f16642 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ aa f16643;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f16644;

    public y9(aa aaVar) {
        this.f16643 = aaVar;
        this.f16641 = aaVar.f4431 - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f16644) {
            jk.m6318("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i2 = this.f16642;
        aa aaVar = this.f16643;
        return y21.m9980(key, aaVar.m4823(i2)) && y21.m9980(entry.getValue(), aaVar.m4825(this.f16642));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f16644) {
            return this.f16643.m4823(this.f16642);
        }
        jk.m6318("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f16644) {
            return this.f16643.m4825(this.f16642);
        }
        jk.m6318("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16642 < this.f16641;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f16644) {
            jk.m6318("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i2 = this.f16642;
        aa aaVar = this.f16643;
        Object m4823 = aaVar.m4823(i2);
        Object m4825 = aaVar.m4825(this.f16642);
        return (m4825 != null ? m4825.hashCode() : 0) ^ (m4823 == null ? 0 : m4823.hashCode());
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            jw0.m6360();
            return null;
        }
        this.f16642++;
        this.f16644 = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f16644) {
            throw new IllegalStateException();
        }
        this.f16643.m4826(this.f16642);
        this.f16642--;
        this.f16641--;
        this.f16644 = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f16644) {
            return this.f16643.m4827(this.f16642, obj);
        }
        jk.m6318("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
