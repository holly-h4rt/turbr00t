package i;

import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fa extends d0 implements RandomAccess {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int[] f5451;

    public fa(int[] iArr) {
        this.f5451 = iArr;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f5451;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (intValue == iArr[i2]) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return Integer.valueOf(this.f5451[i2]);
    }

    @Override // i.d0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f5451;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (intValue == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5451.length == 0;
    }

    @Override // i.d0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f5451;
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i2 = length - 1;
            if (intValue == iArr[length]) {
                return length;
            }
            if (i2 < 0) {
                return -1;
            }
            length = i2;
        }
    }

    @Override // i.t
    /* renamed from: ۦۖ۫ */
    public final int mo3796() {
        return this.f5451.length;
    }
}
