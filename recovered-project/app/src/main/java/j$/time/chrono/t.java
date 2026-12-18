package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalDateTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t extends a implements Serializable {
    public static final t c = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    private t() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static boolean t(long j) {
        return (3 & j) == 0 && (j % 100 != 0 || j % 400 == 0);
    }

    @Override // j$.time.chrono.m
    public final String getId() {
        return "ISO";
    }

    @Override // j$.time.chrono.m
    public final String p() {
        return "iso8601";
    }

    @Override // j$.time.chrono.m
    public final n u(int i2) {
        if (i2 == 0) {
            return u.BCE;
        }
        if (i2 == 1) {
            return u.CE;
        }
        j$.time.f.a("Invalid era: ", i2);
        return null;
    }

    public Object writeReplace() {
        return new f0((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final b x(j$.time.temporal.n nVar) {
        return LocalDate.z(nVar);
    }

    @Override // j$.time.chrono.m
    public final e y(LocalDateTime localDateTime) {
        return LocalDateTime.t(localDateTime);
    }
}
