package i;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sn1 extends ox1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final pa f13551;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f13552;

    public sn1(LinkedHashMap linkedHashMap, boolean z) {
        this.f13552 = linkedHashMap;
        this.f13551 = new pa(z);
    }

    public /* synthetic */ sn1(boolean z) {
        this(new LinkedHashMap(), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[LOOP:0: B:10:0x0026->B:26:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof sn1)) {
            return false;
        }
        LinkedHashMap linkedHashMap = ((sn1) obj).f13552;
        LinkedHashMap linkedHashMap2 = this.f13552;
        if (linkedHashMap != linkedHashMap2) {
            if (linkedHashMap.size() != linkedHashMap2.size()) {
                return false;
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object obj2 = linkedHashMap2.get(entry.getKey());
                    if (obj2 != null) {
                        Object value = entry.getValue();
                        if (!(value instanceof byte[])) {
                            z = y21.m9980(value, obj2);
                        } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                            z = true;
                        }
                        if (z) {
                            return false;
                        }
                    }
                    z = false;
                    if (z) {
                    }
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.f13552.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i2 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i2;
    }

    public final String toString() {
        return lr.m6817(this.f13552.entrySet(), ",\n", "{\n", "\n}", qj0.f12333, 24);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9184(mx1 mx1Var, Object obj) {
        mx1Var.getClass();
        m9185();
        LinkedHashMap linkedHashMap = this.f13552;
        if (obj == null) {
            m9185();
            linkedHashMap.remove(mx1Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(lr.m6850((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(mx1Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(mx1Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(mx1Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9185() {
        if (this.f13551.f11588.get()) {
            jk.m6318("Do mutate preferences once returned to DataStore.");
        }
    }

    @Override // i.ox1
    /* renamed from: ۦۖ۫ */
    public final Map mo7983() {
        ut1 ut1Var;
        Set<Map.Entry> entrySet = this.f13552.entrySet();
        int m6547 = kh1.m6547(nr.m7566(entrySet, 10));
        if (m6547 < 16) {
            m6547 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ut1Var = new ut1(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ut1Var = new ut1(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ut1Var.f14851, ut1Var.f14852);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9186(mx1 mx1Var, Object obj) {
        mx1Var.getClass();
        m9184(mx1Var, obj);
    }
}
