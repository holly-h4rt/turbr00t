package i;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bj1 extends d0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final f6 f3299;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f3300;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final List f3301;

    public bj1(f6 f6Var, da1 da1Var, ArrayList arrayList, qn1 qn1Var) {
        if (qn1Var.f12415 != arrayList.size() + 1) {
            jk.m6316("Outline progress size is expected to be the cubics size + 1");
            throw null;
        }
        int i2 = qn1Var.f12415;
        if (i2 == 0) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        float[] fArr = qn1Var.f12416;
        int i3 = 0;
        float f = 0.0f;
        if (fArr[0] != 0.0f) {
            jk.m6316("First outline progress value is expected to be zero");
            throw null;
        }
        if (i2 == 0) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        if (fArr[i2 - 1] != 1.0f) {
            jk.m6316("Last outline progress value is expected to be one");
            throw null;
        }
        this.f3299 = f6Var;
        this.f3301 = da1Var;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i3 < size) {
            int i4 = i3 + 1;
            if (qn1Var.m8685(i4) - qn1Var.m8685(i3) > 1.0E-4f) {
                arrayList2.add(new aj1(this, (py) arrayList.get(i3), f, qn1Var.m8685(i4)));
                f = qn1Var.m8685(i4);
            }
            i3 = i4;
        }
        aj1 aj1Var = (aj1) vs1.m9742(1, arrayList2);
        float f2 = aj1Var.f2755;
        if (1.0f < f2) {
            jk.m6316("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            throw null;
        }
        aj1Var.f2755 = f2;
        aj1Var.f2752 = 1.0f;
        this.f3300 = arrayList2;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof aj1) {
            return super.contains((aj1) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return (aj1) this.f3300.get(i2);
    }

    @Override // i.d0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof aj1) {
            return super.indexOf((aj1) obj);
        }
        return -1;
    }

    @Override // i.d0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof aj1) {
            return super.lastIndexOf((aj1) obj);
        }
        return -1;
    }

    @Override // i.t
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int mo3796() {
        return this.f3300.size();
    }
}
