package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m70 extends wj0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final wj0 f9455;

    public m70(wj0 wj0Var) {
        wj0Var.getClass();
        this.f9455 = wj0Var;
    }

    @Override // i.wj0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9455.close();
    }

    public final String toString() {
        return a42.f2510.getOrCreateKotlinClass(m70.class).getSimpleName() + '(' + this.f9455 + ')';
    }

    @Override // i.wj0
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void mo7182(zu1 zu1Var) {
        zu1Var.getClass();
        this.f9455.mo7182(zu1Var);
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void mo7183(zu1 zu1Var) {
        zu1Var.getClass();
        this.f9455.mo7183(zu1Var);
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo7184(zu1 zu1Var, zu1 zu1Var2) {
        zu1Var.getClass();
        zu1Var2.getClass();
        this.f9455.mo7184(zu1Var, zu1Var2);
    }

    @Override // i.wj0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final nf2 mo7185(zu1 zu1Var) {
        zu1Var.getClass();
        return this.f9455.mo7185(zu1Var);
    }

    @Override // i.wj0
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final r61 mo7186(zu1 zu1Var) {
        return this.f9455.mo7186(zu1Var);
    }

    @Override // i.wj0
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final List mo7187(zu1 zu1Var) {
        List<zu1> mo7187 = this.f9455.mo7187(zu1Var);
        ArrayList arrayList = new ArrayList();
        for (zu1 zu1Var2 : mo7187) {
            zu1Var2.getClass();
            arrayList.add(zu1Var2);
        }
        pr.m8237(arrayList);
        return arrayList;
    }

    @Override // i.wj0
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final c30 mo7188(zu1 zu1Var) {
        zu1Var.getClass();
        c30 mo7188 = this.f9455.mo7188(zu1Var);
        if (mo7188 == null) {
            return null;
        }
        zu1 zu1Var2 = (zu1) mo7188.f3542;
        if (zu1Var2 == null) {
            return mo7188;
        }
        boolean z = mo7188.f3546;
        boolean z2 = mo7188.f3548;
        Long l = (Long) mo7188.f3540;
        Long l2 = (Long) mo7188.f3541;
        Long l3 = (Long) mo7188.f3544;
        Long l4 = (Long) mo7188.f3545;
        Map map = (Map) mo7188.f3543;
        map.getClass();
        return new c30(z, z2, zu1Var2, l, l2, l3, l4, map);
    }

    @Override // i.wj0
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final fg2 mo7189(zu1 zu1Var) {
        zu1Var.getClass();
        return this.f9455.mo7189(zu1Var);
    }

    @Override // i.wj0
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final nf2 mo7190(zu1 zu1Var) {
        zu1Var.getClass();
        zu1 m10428 = zu1Var.m10428();
        if (m10428 != null) {
            t9 t9Var = new t9();
            while (m10428 != null && !m9806(m10428)) {
                t9Var.addFirst(m10428);
                m10428 = m10428.m10428();
            }
            Iterator<E> it = t9Var.iterator();
            while (it.hasNext()) {
                mo7182((zu1) it.next());
            }
        }
        return this.f9455.mo7190(zu1Var);
    }
}
