package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class py {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float[] f11894;

    public py(float[] fArr) {
        this.f11894 = fArr;
        if (fArr.length == 8) {
            return;
        }
        jk.m6316("Points array size should be 8");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py)) {
            return false;
        }
        return Arrays.equals(this.f11894, ((py) obj).f11894);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11894);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("anchor0: (");
        float[] fArr = this.f11894;
        sb.append(fArr[0]);
        sb.append(", ");
        sb.append(fArr[1]);
        sb.append(") control0: (");
        sb.append(fArr[2]);
        sb.append(", ");
        sb.append(fArr[3]);
        sb.append("), control1: (");
        sb.append(fArr[4]);
        sb.append(", ");
        sb.append(fArr[5]);
        sb.append("), anchor1: (");
        sb.append(m8286());
        sb.append(", ");
        sb.append(m8285());
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.pn1, i.py] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final pn1 m8282(fd1 fd1Var) {
        float[] fArr = new float[8];
        ?? pyVar = new py(fArr);
        float[] fArr2 = this.f11894;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        pyVar.m8232(fd1Var, 0);
        pyVar.m8232(fd1Var, 2);
        pyVar.m8232(fd1Var, 4);
        pyVar.m8232(fd1Var, 6);
        return pyVar;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m8283() {
        float[] fArr = this.f11894;
        return Math.abs(fArr[0] - m8286()) < 1.0E-4f && Math.abs(fArr[1] - m8285()) < 1.0E-4f;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ut1 m8284(float f) {
        float f2 = 1.0f - f;
        long m8287 = m8287(f);
        float[] fArr = this.f11894;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = f2 * f2;
        float f8 = 2.0f * f2 * f;
        float f9 = f * f;
        return new ut1(ji.m6274(f3, f4, (f3 * f2) + (f5 * f), (f6 * f) + (f4 * f2), (fArr[4] * f9) + (f5 * f8) + (f3 * f7), (f6 * f8) + (f4 * f7) + (fArr[5] * f9), e10.m5023(m8287), e10.m5017(m8287)), ji.m6274(e10.m5023(m8287), e10.m5017(m8287), (m8286() * f9) + (fArr[4] * f8) + (fArr[2] * f7), (m8285() * f9) + (fArr[5] * f8) + (fArr[3] * f7), (m8286() * f) + (fArr[4] * f2), (m8285() * f) + (fArr[5] * f2), m8286(), m8285()));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m8285() {
        return this.f11894[7];
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m8286() {
        return this.f11894[6];
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long m8287(float f) {
        float f2 = 1.0f - f;
        float[] fArr = this.f11894;
        float f3 = f2 * f2 * f2;
        float f4 = 3.0f * f;
        float f5 = f4 * f2 * f2;
        float f6 = f4 * f * f2;
        float f7 = (fArr[4] * f6) + (fArr[2] * f5) + (fArr[0] * f3);
        float f8 = f * f * f;
        return gl0.m5679((m8286() * f8) + f7, (m8285() * f8) + (fArr[5] * f6) + (fArr[3] * f5) + (fArr[1] * f3));
    }
}
