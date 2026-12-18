package i;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y91 extends AbstractSet {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16647;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ aa1 f16648;

    public /* synthetic */ y91(aa1 aa1Var, int i2) {
        this.f16647 = i2;
        this.f16648 = aa1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f16648.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        z91 m3391;
        int i2 = this.f16647;
        aa1 aa1Var = this.f16648;
        if (i2 != 0) {
            return aa1Var.containsKey(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            z91 z91Var = null;
            if (key != null) {
                try {
                    m3391 = aa1Var.m3391(key, false);
                } catch (ClassCastException unused) {
                }
                if (m3391 != null && Objects.equals(m3391.f17209, entry.getValue())) {
                    z91Var = m3391;
                }
                if (z91Var != null) {
                    return true;
                }
            }
            m3391 = null;
            if (m3391 != null) {
                z91Var = m3391;
            }
            if (z91Var != null) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.f16647;
        aa1 aa1Var = this.f16648;
        return i2 != 0 ? new x91(aa1Var, 1) : new x91(aa1Var, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        z91 m3391;
        int i2 = this.f16647;
        aa1 aa1Var = this.f16648;
        z91 z91Var = null;
        if (i2 != 0) {
            if (obj != null) {
                try {
                    z91Var = aa1Var.m3391(obj, false);
                } catch (ClassCastException unused) {
                }
            }
            if (z91Var == null) {
                return false;
            }
        } else {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            if (key != null) {
                try {
                    m3391 = aa1Var.m3391(key, false);
                } catch (ClassCastException unused2) {
                }
                if (m3391 != null && Objects.equals(m3391.f17209, entry.getValue())) {
                    z91Var = m3391;
                }
                if (z91Var == null) {
                    return false;
                }
            }
            m3391 = null;
            if (m3391 != null) {
                z91Var = m3391;
            }
            if (z91Var == null) {
            }
        }
        aa1Var.m3392(z91Var, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f16648.f2618;
    }
}
