package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lm extends co0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ nm f9038;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mm f9039;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(nm nmVar, mm mmVar, nf2 nf2Var) {
        super(nf2Var);
        this.f9038 = nmVar;
        this.f9039 = mmVar;
    }

    @Override // i.co0, i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        nm nmVar = this.f9038;
        mm mmVar = this.f9039;
        synchronized (nmVar) {
            if (mmVar.f9699) {
                return;
            }
            mmVar.f9699 = true;
            super.close();
            ((qm) this.f9039.f9698).m8655();
        }
    }
}
