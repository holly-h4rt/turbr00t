package org.jsoup.nodes;

import i.jk;
import java.util.Arrays;
import java.util.Objects;
import org.jsoup.internal.LineMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public LineMap f18570 = Range.f18547;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f18569 = -1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f18571 = -1;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f18568 = -1;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f18566 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int[] f18567 = Range.f18545;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f18569 == eVar.f18569 && this.f18571 == eVar.f18571 && this.f18568 == eVar.f18568 && this.f18566 == eVar.f18566 && Arrays.equals(this.f18567, eVar.f18567)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18567) + (Objects.hash(Integer.valueOf(this.f18569), Integer.valueOf(this.f18571), Integer.valueOf(this.f18568), Integer.valueOf(this.f18566)) * 31);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final e m11111() {
        e eVar = new e();
        eVar.f18570 = this.f18570;
        eVar.f18569 = this.f18569;
        eVar.f18571 = this.f18571;
        eVar.f18568 = this.f18568;
        eVar.f18566 = this.f18566;
        int[] iArr = this.f18567;
        eVar.f18567 = iArr.length == 0 ? Range.f18545 : (int[]) iArr.clone();
        return eVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m11112(int i2, LineMap lineMap, int i3, int i4, int i5, int i6) {
        if (i3 < 0 || i4 < 0 || i5 < 0 || i6 < 0) {
            jk.m6316("Attribute range positions must be non-negative");
            return;
        }
        m11113(lineMap);
        int i7 = i2 << 2;
        int i8 = i7 + 2;
        int i9 = i7 + 4;
        int[] iArr = this.f18567;
        int length = iArr.length;
        if (length < i9) {
            int[] copyOf = Arrays.copyOf(iArr, i9);
            this.f18567 = copyOf;
            Arrays.fill(copyOf, length, copyOf.length, -1);
        }
        int[] iArr2 = this.f18567;
        iArr2[i7] = i3;
        iArr2[i7 + 1] = i4;
        iArr2[i8] = i5;
        iArr2[i7 + 3] = i6;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m11113(LineMap lineMap) {
        LineMap lineMap2 = this.f18570;
        if (lineMap2 == Range.f18547) {
            this.f18570 = lineMap;
        } else if (lineMap2 != lineMap) {
            jk.m6316("Source ranges must come from the same parse");
        }
    }
}
