package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cm2 extends bm2 {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Runnable f3790;

    public cm2(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f3790 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3790.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f3790;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(e10.m5020(runnable));
        sb.append(", ");
        sb.append(this.f3331);
        sb.append(", ");
        return zw1.m10446(sb, this.f3332 ? "Blocking" : "Non-blocking", ']');
    }
}
