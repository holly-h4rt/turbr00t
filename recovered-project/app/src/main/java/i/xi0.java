package i;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xi0 extends yi0 {
    public final String toString() {
        return "Edge";
    }

    @Override // i.yi0
    /* renamed from: ۦۖ۫ */
    public final yi0 mo9805(fd1 fd1Var) {
        da1 m8490 = qe3.m8490();
        List list = this.f16769;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            m8490.add(((py) list.get(i2)).m8282(fd1Var));
        }
        da1 m8497 = qe3.m8497(m8490);
        m8497.getClass();
        return new yi0(m8497);
    }
}
