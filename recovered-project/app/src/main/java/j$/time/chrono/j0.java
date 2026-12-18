package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j0 extends d {
    private static final long serialVersionUID = -8722293800195731463L;
    public final transient LocalDate a;

    public j0(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 8, this);
    }

    @Override // j$.time.chrono.b
    public final long A() {
        return this.a.A();
    }

    @Override // j$.time.chrono.b
    public final e B(LocalTime localTime) {
        return new g(this, localTime);
    }

    @Override // j$.time.chrono.b
    public final n C() {
        return I() >= 1 ? k0.BE : k0.BEFORE_BE;
    }

    @Override // j$.time.chrono.d
    public final b E(long j) {
        return K(this.a.P(j));
    }

    @Override // j$.time.chrono.d
    /* renamed from: G */
    public final b w(j$.time.temporal.o oVar) {
        return (j0) super.w(oVar);
    }

    public final int I() {
        return this.a.getYear() + 543;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r2 != 7) goto L18;
     */
    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j0 h(long j, j$.time.temporal.q qVar) {
        LocalDate localDate;
        LocalDate U;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (j0) super.h(j, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (g(aVar) == j) {
            return this;
        }
        int[] iArr = i0.a;
        int i2 = iArr[aVar.ordinal()];
        if (i2 != 4) {
            if (i2 == 5) {
                h0.c.t(aVar).b(j, aVar);
                U = this.a.O(j - (((I() * 12) + this.a.getMonthValue()) - 1));
                return K(U);
            }
            if (i2 != 6) {
            }
        }
        int a = h0.c.t(aVar).a(j, aVar);
        int i3 = iArr[aVar.ordinal()];
        if (i3 == 4) {
            localDate = this.a;
            if (I() < 1) {
                a = 1 - a;
            }
        } else {
            if (i3 != 6) {
                if (i3 == 7) {
                    U = this.a.U((-542) - I());
                    return K(U);
                }
                U = this.a.h(j, qVar);
                return K(U);
            }
            localDate = this.a;
        }
        U = localDate.U(a - 543);
        return K(U);
    }

    public final j0 K(LocalDate localDate) {
        return !localDate.equals(this.a) ? new j0(localDate) : this;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final b a(long j, j$.time.temporal.s sVar) {
        return (j0) super.a(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (j0) super.a(j, sVar);
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return h0.c;
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            return this.a.equals(((j0) obj).a);
        }
        return false;
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        int I;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        int i2 = i0.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i2 == 4) {
            I = I();
            if (I < 1) {
                I = 1 - I;
            }
        } else {
            if (i2 == 5) {
                return ((I() * 12) + this.a.getMonthValue()) - 1;
            }
            if (i2 != 6) {
                if (i2 != 7) {
                    return this.a.g(qVar);
                }
                return I() < 1 ? 0 : 1;
            }
            I = I();
        }
        return I;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        h0.c.getClass();
        return this.a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (j0) super.w(localDate);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.t(this);
        }
        if (!f(qVar)) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i2 = i0.a[aVar.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return this.a.j(qVar);
        }
        if (i2 != 4) {
            return h0.c.t(aVar);
        }
        j$.time.temporal.u uVar = j$.time.temporal.a.YEAR.b;
        return j$.time.temporal.u.e(1L, I() <= 0 ? (-(uVar.a + 543)) + 1 : uVar.d + 543);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b k(long j, j$.time.temporal.s sVar) {
        return (j0) super.k(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m k(long j, j$.time.temporal.s sVar) {
        return (j0) super.k(j, sVar);
    }

    @Override // j$.time.chrono.d
    public final b t(long j) {
        return K(this.a.N(j));
    }

    @Override // j$.time.chrono.d
    public final b z(long j) {
        return K(this.a.O(j));
    }
}
