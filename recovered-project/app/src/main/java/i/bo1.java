package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bo1 implements on, s93 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final qn f3341;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ co1 f3342;

    public bo1(co1 co1Var, qn qnVar) {
        this.f3342 = co1Var;
        this.f3341 = qnVar;
    }

    @Override // i.bx
    public final kx getContext() {
        return this.f3341.f12411;
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        this.f3341.resumeWith(obj);
    }

    @Override // i.on
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo3807(Object obj) {
        this.f3341.mo3807(obj);
    }

    @Override // i.on
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void mo3808(Object obj, pq0 pq0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = co1.f3796;
        co1 co1Var = this.f3342;
        atomicReferenceFieldUpdater.set(co1Var, null);
        s sVar = new s(co1Var, this);
        qn qnVar = this.f3341;
        qnVar.m8675(zw2.f17509, qnVar.f12778, new pn(sVar, 0));
    }

    @Override // i.s93
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo3809(qc2 qc2Var, int i2) {
        this.f3341.mo3809(qc2Var, i2);
    }

    @Override // i.on
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ne0 mo3810(Object obj, pq0 pq0Var) {
        co1 co1Var = this.f3342;
        pn pnVar = new pn(co1Var, this);
        ne0 m8674 = this.f3341.m8674((zw2) obj, pnVar);
        if (m8674 != null) {
            co1.f3796.set(co1Var, null);
        }
        return m8674;
    }
}
