package i;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class an1 implements xw0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AtomicBoolean f2793 = new AtomicBoolean(false);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final fu f2794 = new fu();

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f2793.get();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3522() {
        this.f2793.set(true);
        try {
            this.f2794.m5445(new hb1(28));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r0.get() != false) goto L7;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xm m3523(xm xmVar) {
        if (xmVar != null) {
            AtomicBoolean atomicBoolean = this.f2793;
            if (!atomicBoolean.get()) {
                this.f2794.m5447(xmVar);
            }
            xmVar.cancel();
        }
        return xmVar;
    }
}
