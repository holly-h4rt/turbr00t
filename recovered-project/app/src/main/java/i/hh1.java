package i;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hh1 extends LinkedHashMap {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final hh1 f6649;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f6650 = true;

    static {
        hh1 hh1Var = new hh1();
        f6649 = hh1Var;
        hh1Var.f6650 = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m5834();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    for (Map.Entry entry : entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            Object value = entry.getValue();
                            Object obj2 = map.get(entry.getKey());
                            if (((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int hashCode;
        int i2 = 0;
        for (Map.Entry entry : entrySet()) {
            Object key = entry.getKey();
            int i3 = 1;
            if (key instanceof byte[]) {
                byte[] bArr = (byte[]) key;
                int length = bArr.length;
                byte[] bArr2 = w21.f15530;
                hashCode = length;
                for (byte b : bArr) {
                    hashCode = (hashCode * 31) + b;
                }
                if (hashCode == 0) {
                    hashCode = 1;
                }
            } else {
                hashCode = key.hashCode();
            }
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                int length2 = bArr3.length;
                byte[] bArr4 = w21.f15530;
                int i4 = length2;
                for (byte b2 : bArr3) {
                    i4 = (i4 * 31) + b2;
                }
                if (i4 != 0) {
                    i3 = i4;
                }
            } else {
                i3 = value.hashCode();
            }
            i2 += hashCode ^ i3;
        }
        return i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m5834();
        byte[] bArr = w21.f15530;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m5834();
        for (Object obj : map.keySet()) {
            byte[] bArr = w21.f15530;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m5834();
        return super.remove(obj);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.LinkedHashMap, i.hh1] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final hh1 m5833() {
        if (isEmpty()) {
            return new hh1();
        }
        ?? linkedHashMap = new LinkedHashMap(this);
        linkedHashMap.f6650 = true;
        return linkedHashMap;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5834() {
        if (!this.f6650) {
            throw new UnsupportedOperationException();
        }
    }
}
