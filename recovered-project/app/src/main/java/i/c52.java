package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c52 extends h52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ak1 f3566;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ wj0 f3567;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ zu1 f3568;

    public c52(zu1 zu1Var, wj0 wj0Var, ak1 ak1Var) {
        this.f3566 = ak1Var;
        this.f3567 = wj0Var;
        this.f3568 = zu1Var;
    }

    @Override // i.h52
    public final long contentLength() {
        Long l = (Long) this.f3567.m9807(this.f3568).f3540;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // i.h52
    public final ak1 contentType() {
        return this.f3566;
    }

    @Override // i.h52
    public final void writeTo(jl jlVar) {
        fg2 mo7189 = this.f3567.mo7189(this.f3568);
        try {
            ((a22) jlVar).mo3320(mo7189);
            mo7189.close();
        } finally {
        }
    }
}
