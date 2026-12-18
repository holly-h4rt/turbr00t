package i;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i13 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean[] f6969;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String[] f6970;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f6971 = new HashMap();

    public i13(ArrayList arrayList, ArrayList arrayList2) {
        this.f6970 = (String[]) arrayList.toArray(new String[0]);
        this.f6969 = new boolean[arrayList2.size()];
        for (int i2 = 0; i2 < this.f6970.length; i2++) {
            this.f6969[i2] = ((Boolean) arrayList2.get(i2)).booleanValue();
            this.f6971.put(this.f6970[i2], Integer.valueOf(i2));
        }
    }
}
