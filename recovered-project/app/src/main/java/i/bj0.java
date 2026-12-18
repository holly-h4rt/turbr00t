package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bj0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public cj0 f3294;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f3295 = 1;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long[] f3296;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f3297;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final xj2 f3298;

    public bj0(ArrayList arrayList, xj2 xj2Var) {
        this.f3297 = arrayList;
        this.f3298 = xj2Var;
        this.f3296 = new long[arrayList.size()];
        long j = Long.MIN_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j = Math.max(j, ((cj0) arrayList.get(i2)).f3743);
            this.f3296[i2] = j;
        }
    }
}
