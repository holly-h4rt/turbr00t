package com.google.android.material.carousel;

import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Arrangement {
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    final float cost;
    final int largeCount;
    float largeSize;
    int mediumCount;
    float mediumSize;
    final int priority;
    int smallCount;
    float smallSize;

    public Arrangement(int i2, float f, float f2, float f3, int i3, float f4, int i4, float f5, int i5, float f6) {
        this.priority = i2;
        this.smallSize = qk0.m8562(f, f2, f3);
        this.smallCount = i3;
        this.mediumSize = f4;
        this.mediumCount = i4;
        this.largeSize = f5;
        this.largeCount = i5;
        fit(f6, f2, f3, f5);
        this.cost = cost(f5);
    }

    private float calculateLargeSize(float f, int i2, float f2, int i3, int i4) {
        if (i2 <= 0) {
            f2 = 0.0f;
        }
        float f3 = i2;
        float f4 = i3 / 2.0f;
        return (f - ((f3 + f4) * f2)) / (i4 + f4);
    }

    private float cost(float f) {
        if (!isValid()) {
            return Float.MAX_VALUE;
        }
        return this.priority * Math.abs(f - this.largeSize);
    }

    public static Arrangement findLowestCostArrangement(float f, float f2, float f3, float f4, int[] iArr, float f5, int[] iArr2, float f6, int[] iArr3) {
        Arrangement arrangement = null;
        int i2 = 1;
        for (int i3 : iArr3) {
            int length = iArr2.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr2[i4];
                int length2 = iArr.length;
                int i6 = 0;
                while (i6 < length2) {
                    int i7 = length;
                    int i8 = i4;
                    int i9 = i2;
                    int i10 = length2;
                    int i11 = i6;
                    Arrangement arrangement2 = new Arrangement(i9, f2, f3, f4, iArr[i6], f5, i5, f6, i3, f);
                    if (arrangement == null || arrangement2.cost < arrangement.cost) {
                        if (arrangement2.cost == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    int i12 = i9 + 1;
                    i6 = i11 + 1;
                    i4 = i8;
                    i2 = i12;
                    length = i7;
                    length2 = i10;
                }
                i4++;
                i2 = i2;
                length = length;
            }
        }
        return arrangement;
    }

    private void fit(float f, float f2, float f3, float f4) {
        float space = f - getSpace();
        int i2 = this.smallCount;
        if (i2 > 0) {
            if (space > 0.0f) {
                float f5 = this.smallSize;
                this.smallSize = Math.min(space / i2, f3 - f5) + f5;
            } else if (space < 0.0f) {
                float f6 = this.smallSize;
                this.smallSize = Math.max(space / i2, f2 - f6) + f6;
            }
        }
        int i3 = this.smallCount;
        float f7 = i3 > 0 ? this.smallSize : 0.0f;
        this.smallSize = f7;
        float calculateLargeSize = calculateLargeSize(f, i3, f7, this.mediumCount, this.largeCount);
        this.largeSize = calculateLargeSize;
        float f8 = (this.smallSize + calculateLargeSize) / 2.0f;
        this.mediumSize = f8;
        int i4 = this.mediumCount;
        if (i4 <= 0 || calculateLargeSize == f4) {
            return;
        }
        float f9 = (f4 - calculateLargeSize) * this.largeCount;
        float min = Math.min(Math.abs(f9), f8 * MEDIUM_ITEM_FLEX_PERCENTAGE * i4);
        float f10 = this.mediumSize;
        int i5 = this.mediumCount;
        if (f9 > 0.0f) {
            this.mediumSize = f10 - (min / i5);
            this.largeSize = (min / this.largeCount) + this.largeSize;
        } else {
            this.mediumSize = (min / i5) + f10;
            this.largeSize -= min / this.largeCount;
        }
    }

    private float getSpace() {
        return (this.smallSize * this.smallCount) + (this.mediumSize * this.mediumCount) + (this.largeSize * this.largeCount);
    }

    private boolean isValid() {
        int i2 = this.largeCount;
        if (i2 > 0 && this.smallCount > 0 && this.mediumCount > 0) {
            float f = this.largeSize;
            float f2 = this.mediumSize;
            if (f <= f2 || f2 <= this.smallSize) {
                return false;
            }
        } else if (i2 > 0 && this.smallCount > 0 && this.largeSize <= this.smallSize) {
            return false;
        }
        return true;
    }

    public int getItemCount() {
        return this.smallCount + this.mediumCount + this.largeCount;
    }

    public String toString() {
        return "Arrangement [priority=" + this.priority + ", smallCount=" + this.smallCount + ", smallSize=" + this.smallSize + ", mediumCount=" + this.mediumCount + ", mediumSize=" + this.mediumSize + ", largeCount=" + this.largeCount + ", largeSize=" + this.largeSize + ", cost=" + this.cost + "]";
    }
}
