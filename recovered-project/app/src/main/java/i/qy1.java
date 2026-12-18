package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qy1 extends u implements ep, zc2 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final gl f12598;

    public qy1(kx kxVar, gl glVar) {
        super(kxVar, true);
        this.f12598 = glVar;
    }

    @Override // i.ep
    public final dl iterator() {
        gl glVar = this.f12598;
        glVar.getClass();
        return new dl(glVar);
    }

    @Override // i.i51
    /* renamed from: ۦۖۙ */
    public final void mo5991(CancellationException cancellationException) {
        this.f12598.m5651(true, cancellationException);
        m5990(cancellationException);
    }

    @Override // i.ep
    /* renamed from: ۦۖۡ */
    public final Object mo5191(ss ssVar) {
        gl glVar = this.f12598;
        glVar.getClass();
        return gl.m5643(glVar, ssVar);
    }

    @Override // i.i51, i.a51
    /* renamed from: ۦۖۢ */
    public final void mo3328(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new b51(mo5988(), null, this);
        }
        mo5991(cancellationException);
    }

    @Override // i.ep
    /* renamed from: ۦۖۦ */
    public final Object mo5193() {
        return this.f12598.mo5193();
    }

    @Override // i.zc2
    /* renamed from: ۦۖۨ */
    public final Object mo5658(bx bxVar, Object obj) {
        return this.f12598.mo5658(bxVar, obj);
    }

    @Override // i.zc2
    /* renamed from: ۦۖ۬ */
    public final Object mo5659(Object obj) {
        return this.f12598.mo5659(obj);
    }

    @Override // i.u
    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final void mo8743(boolean z, Throwable th) {
        if (this.f12598.m5651(false, th) || z) {
            return;
        }
        bd3.m3758(this.f14319, th);
    }

    @Override // i.u
    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final void mo8744(Object obj) {
        this.f12598.m5655(null);
    }
}
