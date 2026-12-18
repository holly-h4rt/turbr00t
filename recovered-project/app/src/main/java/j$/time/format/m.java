package j$.time.format;

import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m implements f {
    public final j$.time.temporal.q a;
    public final v b;
    public final b c;
    public volatile i d;

    public m(j$.time.temporal.q qVar, v vVar, b bVar) {
        this.a = qVar;
        this.b = vVar;
        this.c = bVar;
    }

    @Override // j$.time.format.f
    public final boolean r(p pVar, StringBuilder sb) {
        Long a = pVar.a(this.a);
        if (a == null) {
            return false;
        }
        if (((j$.time.chrono.m) pVar.a.b(j$.time.temporal.r.b)) != null) {
            j$.time.chrono.t tVar = j$.time.chrono.t.c;
        }
        b bVar = this.c;
        long longValue = a.longValue();
        v vVar = this.b;
        Locale locale = pVar.b.b;
        String a2 = bVar.a.a(longValue, vVar);
        if (a2 != null) {
            sb.append(a2);
            return true;
        }
        if (this.d == null) {
            this.d = new i(this.a, 1, 19, u.NORMAL);
        }
        return this.d.r(pVar, sb);
    }

    public final String toString() {
        StringBuilder sb;
        v vVar = v.FULL;
        v vVar2 = this.b;
        j$.time.temporal.q qVar = this.a;
        if (vVar2 == vVar) {
            sb = new StringBuilder("Text(");
            sb.append(qVar);
        } else {
            sb = new StringBuilder("Text(");
            sb.append(qVar);
            sb.append(",");
            sb.append(vVar2);
        }
        sb.append(")");
        return sb.toString();
    }
}
