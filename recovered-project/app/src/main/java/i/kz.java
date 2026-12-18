package i;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kz {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final kz f8713;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f8714;

    static {
        kz kzVar = new kz(new LinkedHashMap());
        uv2.m9592(kzVar);
        f8713 = kzVar;
    }

    public kz(kz kzVar) {
        kzVar.getClass();
        this.f8714 = new HashMap(kzVar.f8714);
    }

    public kz(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.f8714 = new HashMap(linkedHashMap);
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null && kz.class.equals(obj.getClass())) {
            HashMap hashMap = ((kz) obj).f8714;
            HashMap hashMap2 = this.f8714;
            Set<String> keySet = hashMap2.keySet();
            if (y21.m9980(keySet, hashMap.keySet())) {
                for (String str : keySet) {
                    Object obj2 = hashMap2.get(str);
                    Object obj3 = hashMap.get(str);
                    if (obj2 == null || obj3 == null) {
                        z = obj2 == obj3;
                    } else {
                        if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                z = ja.m6216(objArr, (Object[]) obj3);
                            }
                        }
                        z = obj2.equals(obj3);
                    }
                    if (z) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = 0;
        for (Map.Entry entry : this.f8714.entrySet()) {
            Object value = entry.getValue();
            i2 += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return i2 * 31;
    }

    public final String toString() {
        return vs1.m9757(new StringBuilder("Data {"), lr.m6817(this.f8714.entrySet(), null, null, null, new lx(1), 31), "}");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m6642(String str) {
        Object obj = this.f8714.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }
}
