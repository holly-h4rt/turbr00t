package i;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oo {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Map f10828;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10829;

    public oo(String str, Map map) {
        String str2;
        this.f10829 = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str3 != null) {
                Locale locale = Locale.US;
                locale.getClass();
                str2 = str3.toLowerCase(locale);
                str2.getClass();
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, str4);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        this.f10828 = unmodifiableMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oo) {
            oo ooVar = (oo) obj;
            if (ooVar.f10829.equals(this.f10829) && y21.m9980(ooVar.f10828, this.f10828)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10828.hashCode() + vs1.m9747(899, 31, this.f10829);
    }

    public final String toString() {
        return this.f10829 + " authParams=" + this.f10828;
    }
}
