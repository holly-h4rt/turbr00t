package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qn1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f12415;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float[] f12416;

    public qn1(int i2) {
        this.f12416 = i2 == 0 ? kl0.f8455 : new float[i2];
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m8684(qn1 qn1Var, int i2) {
        String str = (i2 & 2) != 0 ? "" : "[";
        String str2 = (i2 & 4) == 0 ? "]" : "";
        qn1Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        float[] fArr = qn1Var.f12416;
        int i3 = qn1Var.f12415;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                sb.append((CharSequence) str2);
                break;
            }
            float f = fArr[i4];
            if (i4 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i4 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(f);
            i4++;
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qn1)) {
            return false;
        }
        qn1 qn1Var = (qn1) obj;
        int i2 = qn1Var.f12415;
        int i3 = this.f12415;
        if (i2 != i3) {
            return false;
        }
        float[] fArr = this.f12416;
        float[] fArr2 = qn1Var.f12416;
        r21 m3648 = b23.m3648(0, i3);
        int i4 = m3648.f11475;
        int i5 = m3648.f11476;
        if (i4 <= i5) {
            while (fArr[i4] == fArr2[i4]) {
                if (i4 != i5) {
                    i4++;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        float[] fArr = this.f12416;
        int i2 = this.f12415;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += Float.hashCode(fArr[i4]) * 31;
        }
        return i3;
    }

    public final String toString() {
        return m8684(this, 25);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m8685(int i2) {
        if (i2 >= 0 && i2 < this.f12415) {
            return this.f12416[i2];
        }
        l50.m6673("Index must be between 0 and size");
        return 0.0f;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8686(float f) {
        int i2 = this.f12415 + 1;
        float[] fArr = this.f12416;
        int length = fArr.length;
        if (length < i2) {
            fArr = Arrays.copyOf(fArr, Math.max(i2, (length * 3) / 2));
            this.f12416 = fArr;
        }
        int i3 = this.f12415;
        fArr[i3] = f;
        this.f12415 = i3 + 1;
    }
}
