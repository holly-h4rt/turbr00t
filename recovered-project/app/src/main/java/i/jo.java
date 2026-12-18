package i;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class jo extends LinkedHashMap {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final HashMap f7945 = new HashMap();

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f7945.clear();
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f7945.containsKey(((String) obj).toLowerCase(Locale.ROOT));
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            String str = (String) this.f7945.get(((String) obj).toLowerCase(Locale.ROOT));
            if (str != null) {
                return super.get(str);
            }
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashMap hashMap = this.f7945;
        String str2 = (String) hashMap.get(lowerCase);
        if (str2 != null) {
            super.remove(str2);
        }
        hashMap.put(lowerCase, str);
        return super.put(str, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashMap hashMap = this.f7945;
            String str2 = (String) hashMap.get(lowerCase);
            if (str2 != null) {
                super.remove(str2);
            }
            hashMap.put(lowerCase, str);
            super.put(str, value);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj instanceof String) {
            String str = (String) this.f7945.remove(((String) obj).toLowerCase(Locale.ROOT));
            if (str != null) {
                return super.remove(str);
            }
        }
        return null;
    }
}
