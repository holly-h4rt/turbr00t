package org.jsoup.internal;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LineMap {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int[] f18473 = new int[0];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f18474;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int[] f18475 = f18473;

    public void addLineStart(int i2) {
        int i3 = this.f18474;
        if (i3 == 0 || i2 > this.f18475[i3 - 1]) {
            int i4 = i3 + 1;
            int[] iArr = this.f18475;
            int length = iArr.length;
            if (length < i4) {
                int i5 = length == 0 ? 16 : length << 1;
                if (i5 >= i4) {
                    i4 = i5;
                }
                iArr = Arrays.copyOf(iArr, i4);
                this.f18475 = iArr;
            }
            int i6 = this.f18474;
            this.f18474 = i6 + 1;
            iArr[i6] = i2;
        }
    }

    public int columnNumber(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int binarySearch = Arrays.binarySearch(this.f18475, 0, this.f18474, i2);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        if (binarySearch != -1) {
            i2 -= this.f18475[binarySearch];
        }
        return i2 + 1;
    }

    public void complete() {
        int[] iArr = this.f18475;
        int length = iArr.length;
        int i2 = this.f18474;
        if (length != i2) {
            this.f18475 = i2 == 0 ? f18473 : Arrays.copyOf(iArr, i2);
        }
    }

    public int lineNumber(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int binarySearch = Arrays.binarySearch(this.f18475, 0, this.f18474, i2);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return binarySearch + 2;
    }
}
