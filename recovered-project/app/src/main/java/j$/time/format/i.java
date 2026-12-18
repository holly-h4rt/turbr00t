package j$.time.format;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class i implements f {
    public static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    public final j$.time.temporal.q a;
    public final int b;
    public final int c;
    public final u d;
    public final int e;

    public i(j$.time.temporal.q qVar, int i2, int i3, u uVar) {
        this.a = qVar;
        this.b = i2;
        this.c = i3;
        this.d = uVar;
        this.e = 0;
    }

    public i(j$.time.temporal.q qVar, int i2, int i3, u uVar, int i4) {
        this.a = qVar;
        this.b = i2;
        this.c = i3;
        this.d = uVar;
        this.e = i4;
    }

    public i a() {
        if (this.e == -1) {
            return this;
        }
        return new i(this.a, this.b, this.c, this.d, -1);
    }

    public i b(int i2) {
        return new i(this.a, this.b, this.c, this.d, this.e + i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0095 A[LOOP:0: B:16:0x008d->B:18:0x0095, LOOP_END] */
    @Override // j$.time.format.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean r(p pVar, StringBuilder sb) {
        char c;
        j$.time.temporal.q qVar = this.a;
        Long a = pVar.a(qVar);
        if (a == null) {
            return false;
        }
        long longValue = a.longValue();
        s sVar = pVar.b.c;
        String l = longValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(longValue));
        int length = l.length();
        int i2 = this.c;
        if (length > i2) {
            throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " exceeds the maximum print width of " + i2);
        }
        sVar.getClass();
        int i3 = this.b;
        u uVar = this.d;
        if (longValue >= 0) {
            int i4 = c.a[uVar.ordinal()];
            if (i4 == 1 ? !(i3 >= 19 || longValue < f[i3]) : i4 == 2) {
                c = '+';
                sb.append(c);
            }
            for (int i5 = 0; i5 < i3 - l.length(); i5++) {
                sb.append('0');
            }
            sb.append(l);
            return true;
        }
        int i6 = c.a[uVar.ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            c = '-';
            sb.append(c);
            while (i5 < i3 - l.length()) {
            }
            sb.append(l);
            return true;
        }
        if (i6 == 4) {
            throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " cannot be negative according to the SignStyle");
        }
        while (i5 < i3 - l.length()) {
        }
        sb.append(l);
        return true;
    }

    public String toString() {
        int i2 = this.c;
        j$.time.temporal.q qVar = this.a;
        u uVar = this.d;
        int i3 = this.b;
        if (i3 == 1 && i2 == 19 && uVar == u.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i3 == i2 && uVar == u.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i3 + ")";
        }
        return "Value(" + qVar + "," + i3 + "," + i2 + "," + uVar + ")";
    }
}
