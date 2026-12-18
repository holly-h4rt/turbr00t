package i;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m52 {
    private volatile AtomicReferenceArray<Object> array;

    public m52(int i2) {
        this.array = new AtomicReferenceArray<>(i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object m7164(int i2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i2 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i2);
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m7165() {
        return this.array.length();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7166(int i2, qx qxVar) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i2 < length) {
            atomicReferenceArray.set(i2, qxVar);
            return;
        }
        int i3 = i2 + 1;
        int i4 = length << 1;
        if (i3 < i4) {
            i3 = i4;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i3);
        for (int i5 = 0; i5 < length; i5++) {
            atomicReferenceArray2.set(i5, atomicReferenceArray.get(i5));
        }
        atomicReferenceArray2.set(i2, qxVar);
        this.array = atomicReferenceArray2;
    }
}
