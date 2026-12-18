package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f31 extends d51 {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5355 = AtomicIntegerFieldUpdater.newUpdater(f31.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final d31 f5356;

    public f31(d31 d31Var) {
        this.f5356 = d31Var;
    }

    @Override // i.d51
    /* renamed from: ۥۡ۬ۗ */
    public final boolean mo4050() {
        return true;
    }

    @Override // i.d51
    /* renamed from: ۦۖۖ */
    public final void mo4051(Throwable th) {
        if (f5355.compareAndSet(this, 0, 1)) {
            this.f5356.invoke(th);
        }
    }
}
