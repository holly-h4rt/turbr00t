package i;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class io extends ConcurrentHashMap {
    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return m6134(obj.toString().toUpperCase(Locale.ROOT)) != null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6132(Object obj, String str) {
        if (d43.m4749(str)) {
            return false;
        }
        return remove(str.toUpperCase(Locale.ROOT), obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object put(Object obj, String str) {
        return super.put(str.toUpperCase(Locale.ROOT), obj);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m6134(String str) {
        if (d43.m4749(str)) {
            return null;
        }
        return get(str.toUpperCase(Locale.ROOT));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object m6135(String str) {
        if (d43.m4749(str)) {
            return null;
        }
        return remove(str.toUpperCase(Locale.ROOT));
    }
}
