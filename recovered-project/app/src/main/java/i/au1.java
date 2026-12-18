package i;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class au1 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final wt1 f2851 = new Object();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final zt1 f2852;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final List f2854;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List f2855;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final SparseBooleanArray f2853 = new SparseBooleanArray();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final aa f2856 = new df2(0);

    /* JADX WARN: Type inference failed for: r6v2, types: [i.df2, i.aa] */
    public au1(ArrayList arrayList, List list) {
        this.f2855 = list;
        this.f2854 = arrayList;
        int size = list.size();
        int i2 = Integer.MIN_VALUE;
        zt1 zt1Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            zt1 zt1Var2 = (zt1) list.get(i3);
            int i4 = zt1Var2.f17476;
            if (i4 > i2) {
                zt1Var = zt1Var2;
                i2 = i4;
            }
        }
        this.f2852 = zt1Var;
    }
}
