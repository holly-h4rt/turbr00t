package i;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f16612 = new LinkedHashMap();

    public final String toString() {
        String simpleName = a42.f2510.getOrCreateKotlinClass(y63.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "ViewModelStore";
        }
        int hashCode = hashCode();
        y21.m9977(16);
        String num = Integer.toString(hashCode, 16);
        num.getClass();
        return simpleName + "@" + num + "(keys=" + lr.m6850(this.f16612.keySet()) + ")";
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10052() {
        LinkedHashMap linkedHashMap = this.f16612;
        Map m6544 = kh1.m6544(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = m6544.values().iterator();
        while (it.hasNext()) {
            ((t63) it.next()).m9237();
        }
    }
}
