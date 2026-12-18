package j$.time.chrono;

import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b0 extends a implements Serializable {
    public static final b0 c = new b0();
    private static final long serialVersionUID = 1039765215346859963L;

    private b0() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.m
    public final String p() {
        return "roc";
    }

    public final j$.time.temporal.u t(j$.time.temporal.a aVar) {
        int i2 = a0.a[aVar.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.b;
            return j$.time.temporal.u.e(uVar.a - 22932, uVar.d - 22932);
        }
        if (i2 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.b;
            return j$.time.temporal.u.f(uVar2.d - 1911, (-uVar2.a) + 1912);
        }
        if (i2 != 3) {
            return aVar.b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.u.e(uVar3.a - 1911, uVar3.d - 1911);
    }

    @Override // j$.time.chrono.m
    public final n u(int i2) {
        if (i2 == 0) {
            return e0.BEFORE_ROC;
        }
        if (i2 == 1) {
            return e0.ROC;
        }
        j$.time.f.a("Invalid era: ", i2);
        return null;
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final b x(j$.time.temporal.n nVar) {
        return nVar instanceof d0 ? (d0) nVar : new d0(LocalDate.z(nVar));
    }
}
