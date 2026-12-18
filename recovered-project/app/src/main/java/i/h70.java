package i;

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class h70 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final tw1 f6500 = new tw1(10);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final df2 f6499 = new df2(0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f6501 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashSet f6498 = new HashSet();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5737(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            jw0.m6363("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f6499.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                m5737(arrayList2.get(i2), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }
}
