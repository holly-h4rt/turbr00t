package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fn2 extends ac2 implements Runnable {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final long f5687;

    public fn2(long j, tu tuVar) {
        super(tuVar, tuVar.getContext());
        this.f5687 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gi.m5599(this.f14319);
        m5990(new en2("Timed out waiting for " + this.f5687 + " ms", this));
    }

    @Override // i.i51
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final String mo5413() {
        return super.mo5413() + "(timeMillis=" + this.f5687 + ')';
    }
}
