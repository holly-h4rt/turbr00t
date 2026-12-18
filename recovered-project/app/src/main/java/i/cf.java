package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cf extends aj0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ df f3696;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(df dfVar) {
        super(1);
        this.f3696 = dfVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        df dfVar = this.f3696;
        return dfVar.O.isFinishing() || !dfVar.m4820();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        this.f3696.O.runOnUiThread(new z4(9, this, (mj0) obj));
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        this.f3696.O.runOnUiThread(new z4(8, this, str));
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        this.f3696.O.runOnUiThread(new bf(this, 1));
    }
}
