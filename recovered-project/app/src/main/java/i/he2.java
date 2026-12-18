package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class he2 extends uk2 implements pq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ ke2 f6606;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ ox1 f6607;

    /* JADX WARN: Type inference failed for: r1v1, types: [i.uk2, i.he2] */
    @Override // i.pq0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ?? uk2Var = new uk2(3, (bx) obj3);
        uk2Var.f6606 = (ke2) obj;
        uk2Var.f6607 = (ox1) obj2;
        return uk2Var.invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        mx1 mx1Var;
        qk0.m8597(obj);
        ke2 ke2Var = this.f6606;
        ox1 ox1Var = this.f6607;
        Set keySet = ox1Var.mo7983().keySet();
        ArrayList arrayList = new ArrayList(nr.m7566(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((mx1) it.next()).f9887);
        }
        Map<String, ?> all = ke2Var.f8378.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = ke2Var.f8377;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kh1.m6547(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = lr.m6850((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        sn1 sn1Var = new sn1(new LinkedHashMap(ox1Var.mo7983()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                mx1Var = new mx1(str);
            } else if (value2 instanceof Float) {
                str.getClass();
                mx1Var = new mx1(str);
            } else if (value2 instanceof Integer) {
                str.getClass();
                mx1Var = new mx1(str);
            } else if (value2 instanceof Long) {
                str.getClass();
                mx1Var = new mx1(str);
            } else if (value2 instanceof String) {
                str.getClass();
                mx1Var = new mx1(str);
            } else if (value2 instanceof Set) {
                str.getClass();
                mx1Var = new mx1(str);
                value2 = (Set) value2;
            }
            sn1Var.m9184(mx1Var, value2);
        }
        return new sn1(new LinkedHashMap(sn1Var.mo7983()), true);
    }
}
