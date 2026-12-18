package i;

import java.util.LinkedList;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vm2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ed1[] f15369;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final vm2[] f15370;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final vm2 f15371;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f15372;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f15373;

    public vm2(Throwable th, Set set) {
        set.add(th);
        this.f15372 = th.getMessage();
        this.f15371 = (th.getCause() == null || set.contains(th.getCause())) ? null : new vm2(th.getCause(), set);
        this.f15373 = th.getClass().getName();
        Throwable[] suppressed = th.getSuppressed();
        LinkedList linkedList = new LinkedList();
        int length = suppressed.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!set.contains(suppressed[i2])) {
                linkedList.add(new vm2(suppressed[i2], set));
            }
        }
        this.f15370 = (vm2[]) linkedList.toArray(new vm2[0]);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length2 = stackTrace.length;
        this.f15369 = new ed1[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            this.f15369[i3] = new ed1(stackTrace[i3], 21);
        }
    }
}
