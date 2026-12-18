package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ej0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ci0 f5061 = new ci0(50, 0.75f, true, 1);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final cj0 f5060 = new cj0(-1, -1, Collections.EMPTY_LIST);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static synchronized void m5152(String str) {
        synchronized (ej0.class) {
            bj0 bj0Var = (bj0) f5061.remove(str);
            if (bj0Var != null) {
                int i2 = bj0Var.f3295 - 1;
                bj0Var.f3295 = i2;
                if (i2 == 0) {
                    bj0Var.f3298.close();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, i.dj0] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static dj0 m5153(List list, xj2 xj2Var) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new k1(15));
        int size = arrayList.size() - 1;
        long j = Long.MAX_VALUE;
        while (size >= 0) {
            cj0 cj0Var = (cj0) arrayList.get(size);
            int i2 = size + 1;
            if (i2 < arrayList.size() && cj0Var.f3744 < ((cj0) arrayList.get(i2)).f3744) {
                j = ((cj0) arrayList.get(i2)).f3744;
            }
            long j2 = j;
            long j3 = cj0Var.f3743;
            if ((j3 == 2147483647L || j3 == 4611686018427387903L) && j2 < j3) {
                arrayList.set(size, new cj0(cj0Var.f3744, j2, cj0Var.f3745));
            }
            size--;
            j = j2;
        }
        bj0 bj0Var = new bj0(arrayList, xj2Var);
        ?? obj = new Object();
        obj.f4494 = bj0Var;
        return obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static cj0 m5154(bj0 bj0Var, long j) {
        if (bj0Var != null) {
            long[] jArr = bj0Var.f3296;
            ArrayList arrayList = bj0Var.f3297;
            if (!arrayList.isEmpty()) {
                cj0 cj0Var = bj0Var.f3294;
                if (cj0Var != null && j >= cj0Var.f3744 && j < cj0Var.f3743) {
                    return null;
                }
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 <= size) {
                    int i3 = (i2 + size) >>> 1;
                    if (j < ((cj0) arrayList.get(i3)).f3744) {
                        size = i3 - 1;
                    } else {
                        i2 = i3 + 1;
                    }
                }
                long j2 = size >= 0 ? ((cj0) arrayList.get(size)).f3744 : Long.MIN_VALUE;
                long j3 = i2 < arrayList.size() ? ((cj0) arrayList.get(i2)).f3744 : Long.MAX_VALUE;
                int i4 = size;
                while (true) {
                    if (i4 < 0) {
                        break;
                    }
                    long j4 = jArr[i4];
                    if (j4 <= j) {
                        j2 = Math.max(j2, j4);
                        break;
                    }
                    i4--;
                }
                ArrayList arrayList2 = new ArrayList();
                long j5 = j2;
                long j6 = j3;
                for (int i5 = i4 + 1; i5 <= size; i5++) {
                    cj0 cj0Var2 = (cj0) arrayList.get(i5);
                    long j7 = cj0Var2.f3743;
                    if (j < j7) {
                        arrayList2.addAll(cj0Var2.f3745);
                        j6 = Math.min(j6, cj0Var2.f3743);
                    } else {
                        j5 = Math.max(j5, j7);
                    }
                }
                bj0Var.f3294 = new cj0(j5, j6, arrayList2);
                if (!arrayList2.isEmpty()) {
                    return bj0Var.f3294;
                }
            }
        }
        return f5060;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static synchronized void m5155(String str, dj0 dj0Var) {
        synchronized (ej0.class) {
            bj0 bj0Var = dj0Var.f4494;
            if (bj0Var == null) {
                throw new IllegalStateException("Subtitle track is closed");
            }
            bj0 bj0Var2 = (bj0) f5061.put(str, bj0Var);
            bj0Var.f3295++;
            bj0Var.f3298.m9923();
            if (bj0Var2 != null) {
                int i2 = bj0Var2.f3295 - 1;
                bj0Var2.f3295 = i2;
                if (i2 == 0) {
                    bj0Var2.f3298.close();
                }
            }
        }
    }
}
