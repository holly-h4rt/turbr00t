package i;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class me2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public HashMap f9577;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7214(int i2, le2 le2Var) {
        HashMap hashMap = this.f9577;
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        if (hashSet == null) {
            hashSet = new HashSet();
            hashMap.put(Integer.valueOf(i2), hashSet);
        }
        hashSet.add(new WeakReference(le2Var));
    }
}
