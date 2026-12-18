package j$.time.chrono;

import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h0 extends a implements Serializable {
    public static final h0 c = new h0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap.put("en", new String[]{"BB", "BE"});
        hashMap.put("th", new String[]{"BB", "BE"});
        hashMap2.put("en", new String[]{"B.B.", "B.E."});
        hashMap2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        hashMap3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        hashMap3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private h0() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.m
    public final String p() {
        return "buddhist";
    }

    public final j$.time.temporal.u t(j$.time.temporal.a aVar) {
        int i2 = g0.a[aVar.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.u uVar = j$.time.temporal.a.PROLEPTIC_MONTH.b;
            return j$.time.temporal.u.e(uVar.a + 6516, uVar.d + 6516);
        }
        if (i2 == 2) {
            j$.time.temporal.u uVar2 = j$.time.temporal.a.YEAR.b;
            return j$.time.temporal.u.f((-(uVar2.a + 543)) + 1, uVar2.d + 543);
        }
        if (i2 != 3) {
            return aVar.b;
        }
        j$.time.temporal.u uVar3 = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.u.e(uVar3.a + 543, uVar3.d + 543);
    }

    @Override // j$.time.chrono.m
    public final n u(int i2) {
        if (i2 == 0) {
            return k0.BEFORE_BE;
        }
        if (i2 == 1) {
            return k0.BE;
        }
        j$.time.f.a("Invalid era: ", i2);
        return null;
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final b x(j$.time.temporal.n nVar) {
        return nVar instanceof j0 ? (j0) nVar : new j0(LocalDate.z(nVar));
    }
}
