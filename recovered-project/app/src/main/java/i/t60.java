package i;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t60 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f13832;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f13833;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final s70 f13834;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int[] f13835;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f13836;

    public t60(s70 s70Var, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i2;
        s60 s60Var;
        int i3;
        this.f13835 = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f13834 = s70Var;
        int size = s70Var.f13380.size();
        this.f13836 = size;
        int size2 = s70Var.f13380.size();
        this.f13833 = size2;
        this.f13832 = true;
        s60 s60Var2 = arrayList.isEmpty() ? null : (s60) arrayList.get(0);
        if (s60Var2 == null || s60Var2.f13369 != 0 || s60Var2.f13368 != 0) {
            arrayList.add(0, new s60(0, 0, 0));
        }
        arrayList.add(new s60(size, size2, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s60 s60Var3 = (s60) it.next();
            for (int i4 = 0; i4 < s60Var3.f13370; i4++) {
                int i5 = s60Var3.f13369 + i4;
                int i6 = s60Var3.f13368 + i4;
                iArr[i5] = (i6 << 4) | 2;
                iArr2[i6] = (i5 << 4) | 2;
            }
        }
        if (this.f13832) {
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                s60 s60Var4 = (s60) it2.next();
                while (true) {
                    i2 = s60Var4.f13369;
                    if (i7 < i2) {
                        if (iArr[i7] == 0) {
                            int size3 = arrayList.size();
                            int i8 = 0;
                            int i9 = 0;
                            while (true) {
                                if (i8 < size3) {
                                    s60Var = (s60) arrayList.get(i8);
                                    while (true) {
                                        i3 = s60Var.f13368;
                                        if (i9 < i3) {
                                            if (iArr2[i9] == 0 && i7 == i9) {
                                                iArr[i7] = (i9 << 4) | 4;
                                                iArr2[i9] = (i7 << 4) | 4;
                                                break;
                                            }
                                            i9++;
                                        }
                                    }
                                }
                                i9 = s60Var.f13370 + i3;
                                i8++;
                            }
                        }
                        i7++;
                    }
                }
                i7 = s60Var4.f13370 + i2;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static u60 m9234(ArrayDeque arrayDeque, int i2, boolean z) {
        u60 u60Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                u60Var = null;
                break;
            }
            u60Var = (u60) it.next();
            if (u60Var.f14468 == i2 && u60Var.f14469 == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            u60 u60Var2 = (u60) it.next();
            int i3 = u60Var2.f14467;
            u60Var2.f14467 = z ? i3 - 1 : i3 + 1;
        }
        return u60Var;
    }
}
