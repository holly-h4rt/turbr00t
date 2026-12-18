package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tq {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f14222;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f14223 = new HashMap();

    public tq(HashMap hashMap) {
        this.f14222 = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            c81 c81Var = (c81) entry.getValue();
            List list = (List) this.f14223.get(c81Var);
            if (list == null) {
                list = new ArrayList();
                this.f14223.put(c81Var, list);
            }
            list.add((uq) entry.getKey());
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9376(List list, k81 k81Var, c81 c81Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                uq uqVar = (uq) list.get(size);
                Method method = uqVar.f14807;
                try {
                    int i2 = uqVar.f14808;
                    if (i2 == 0) {
                        method.invoke(obj, null);
                    } else if (i2 == 1) {
                        method.invoke(obj, k81Var);
                    } else if (i2 == 2) {
                        method.invoke(obj, k81Var, c81Var);
                    }
                } catch (IllegalAccessException e) {
                    jw0.m6359(e);
                    return;
                } catch (InvocationTargetException e2) {
                    jk.m6320("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
