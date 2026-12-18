package i;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bl {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int[] f3314 = {8000, 8000, 2000, 2000};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f3313 = {4000, 4000, m31.DEFAULT_DRAG_ANIMATION_DURATION, m31.DEFAULT_DRAG_ANIMATION_DURATION};

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicReferenceArray f3316 = new AtomicReferenceArray(4);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicReferenceArray f3315 = new AtomicReferenceArray(4);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final char[] m3797(int i2, int i3) {
        int i4 = f3313[i2];
        if (i3 < i4) {
            i3 = i4;
        }
        char[] cArr = (char[]) this.f3315.getAndSet(i2, null);
        return (cArr == null || cArr.length < i3) ? new char[i3] : cArr;
    }
}
