package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x93 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final byte[] f16153;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f16154;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f16155;

    public x93(String str) {
        this.f16154 = str;
        this.f16153 = null;
        this.f16155 = 0;
    }

    public x93(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f16153 = bArr;
        this.f16154 = null;
        this.f16155 = 1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9906(int i2) {
        int i3 = this.f16155;
        if (i2 == i3) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(i3 != 0 ? i3 != 1 ? "Unknown" : "ArrayBuffer" : "String");
        sb.append(" expected, but got ");
        sb.append(i2 != 0 ? i2 != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb.toString());
    }
}
