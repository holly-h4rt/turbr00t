package i;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e72 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final da1 f4901;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f4902;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List f4903;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f4904;

    /* JADX WARN: Multi-variable type inference failed */
    public e72(AbstractList abstractList, float f, float f2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        char c;
        py pyVar;
        py pyVar2;
        List list;
        char c2;
        abstractList.getClass();
        this.f4903 = abstractList;
        this.f4902 = f;
        this.f4904 = f2;
        da1 m8490 = qe3.m8490();
        char c3 = 3;
        if (abstractList.size() <= 0 || ((yi0) abstractList.get(0)).f16769.size() != 3) {
            arrayList = null;
            arrayList2 = null;
        } else {
            ut1 m8284 = ((py) ((yi0) abstractList.get(0)).f16769.get(1)).m8284(0.5f);
            py pyVar3 = (py) m8284.f14851;
            py pyVar4 = (py) m8284.f14852;
            arrayList2 = mr.m7315(((yi0) abstractList.get(0)).f16769.get(0), pyVar3);
            arrayList = mr.m7315(pyVar4, ((yi0) abstractList.get(0)).f16769.get(2));
        }
        int size = abstractList.size();
        if (size >= 0) {
            int i2 = 0;
            pyVar = null;
            pyVar2 = null;
            while (true) {
                if (i2 == 0 && arrayList != null) {
                    list = arrayList;
                } else if (i2 != this.f4903.size()) {
                    list = ((yi0) this.f4903.get(i2)).f16769;
                } else {
                    if (arrayList2 == null) {
                        c = c3;
                        break;
                    }
                    list = arrayList2;
                }
                int size2 = list.size();
                int i3 = 0;
                while (i3 < size2) {
                    py pyVar5 = (py) list.get(i3);
                    if (pyVar5.m8283()) {
                        c2 = c3;
                        if (pyVar2 != null) {
                            float[] fArr = pyVar2.f11894;
                            fArr[6] = pyVar5.m8286();
                            fArr[7] = pyVar5.m8285();
                        }
                    } else {
                        if (pyVar2 != null) {
                            m8490.add(pyVar2);
                        }
                        c2 = c3;
                        if (pyVar == null) {
                            pyVar = pyVar5;
                            pyVar2 = pyVar;
                        } else {
                            pyVar2 = pyVar5;
                        }
                    }
                    i3++;
                    c3 = c2;
                }
                c = c3;
                if (i2 == size) {
                    break;
                }
                i2++;
                c3 = c;
            }
        } else {
            c = 3;
            pyVar = null;
            pyVar2 = null;
        }
        if (pyVar2 != null && pyVar != null) {
            float[] fArr2 = pyVar2.f11894;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            float f5 = fArr2[2];
            float f6 = fArr2[c];
            float f7 = fArr2[4];
            float f8 = fArr2[5];
            float[] fArr3 = pyVar.f11894;
            m8490.add(ji.m6274(f3, f4, f5, f6, f7, f8, fArr3[0], fArr3[1]));
        }
        da1 m8497 = qe3.m8497(m8490);
        this.f4901 = m8497;
        Object obj = m8497.get(m8497.mo3951() - 1);
        int mo3951 = m8497.mo3951();
        int i4 = 0;
        while (i4 < mo3951) {
            py pyVar6 = (py) this.f4901.get(i4);
            py pyVar7 = (py) obj;
            if (Math.abs(pyVar6.f11894[0] - pyVar7.m8286()) > 1.0E-4f || Math.abs(pyVar6.f11894[1] - pyVar7.m8285()) > 1.0E-4f) {
                jk.m6316("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
                throw null;
            }
            i4++;
            obj = pyVar6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e72)) {
            return false;
        }
        return y21.m9980(this.f4903, ((e72) obj).f4903);
    }

    public final int hashCode() {
        return this.f4903.hashCode();
    }

    public final String toString() {
        return "[RoundedPolygon. Cubics = " + lr.m6817(this.f4901, null, null, null, null, 63) + " || Features = " + lr.m6817(this.f4903, null, null, null, null, 63) + " || Center = (" + this.f4902 + ", " + this.f4904 + ")]";
    }
}
