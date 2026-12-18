package j$.time.chrono;

import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w extends a implements Serializable {
    public static final w c = new w();
    private static final long serialVersionUID = 459996390165777884L;

    private w() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.m
    public final String p() {
        return "japanese";
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000a. Please report as an issue. */
    public final j$.time.temporal.u t(j$.time.temporal.a aVar) {
        long j;
        long j2;
        long year;
        long j3;
        switch (v.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                j$.time.f.c("Unsupported field: ", aVar);
                return null;
            case 5:
                z[] zVarArr = z.e;
                int length = zVarArr.length - 1;
                int year2 = zVarArr[length].b.getYear();
                int year3 = 1000000000 - zVarArr[length].b.getYear();
                int year4 = zVarArr[0].b.getYear();
                int i2 = 1;
                while (true) {
                    z[] zVarArr2 = z.e;
                    if (i2 >= zVarArr2.length) {
                        j = year3;
                        j2 = 999999999 - year2;
                        return j$.time.temporal.u.f(j, j2);
                    }
                    z zVar = zVarArr2[i2];
                    year3 = Math.min(year3, (zVar.b.getYear() - year4) + 1);
                    year4 = zVar.b.getYear();
                    i2++;
                }
            case 6:
                z zVar2 = z.d;
                j = j$.time.temporal.a.DAY_OF_YEAR.b.c;
                for (z zVar3 : z.e) {
                    j = Math.min(j, ((zVar3.b.J() ? 366 : 365) - zVar3.b.I()) + 1);
                    if (zVar3.p() != null) {
                        j = Math.min(j, zVar3.p().b.I() - 1);
                    }
                }
                j2 = j$.time.temporal.a.DAY_OF_YEAR.b.d;
                return j$.time.temporal.u.f(j, j2);
            case 7:
                year = y.d.getYear();
                j3 = 999999999;
                return j$.time.temporal.u.e(year, j3);
            case 8:
                year = z.d.a;
                z[] zVarArr3 = z.e;
                j3 = zVarArr3[zVarArr3.length - 1].a;
                return j$.time.temporal.u.e(year, j3);
            default:
                return aVar.b;
        }
    }

    @Override // j$.time.chrono.m
    public final n u(int i2) {
        return z.r(i2);
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final b x(j$.time.temporal.n nVar) {
        return nVar instanceof y ? (y) nVar : new y(LocalDate.z(nVar));
    }
}
