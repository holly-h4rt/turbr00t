package i;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class kh1 extends e10 {
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static Map m6543(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            return yf0.f16742;
        }
        if (size == 1) {
            ut1 ut1Var = (ut1) list.get(0);
            ut1Var.getClass();
            Map singletonMap = Collections.singletonMap(ut1Var.f14851, ut1Var.f14852);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ut1 ut1Var2 = (ut1) it.next();
            linkedHashMap.put(ut1Var2.f14851, ut1Var2.f14852);
        }
        return linkedHashMap;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static Map m6544(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return yf0.f16742;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static Object m6545(Map map, Object obj) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final void m6546(HashMap hashMap, ut1[] ut1VarArr) {
        for (ut1 ut1Var : ut1VarArr) {
            hashMap.put(ut1Var.f14851, ut1Var.f14852);
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static int m6547(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static Map m6548(ut1... ut1VarArr) {
        int length = ut1VarArr.length;
        if (length <= 0) {
            return yf0.f16742;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547(length));
        m6546(linkedHashMap, ut1VarArr);
        return linkedHashMap;
    }
}
