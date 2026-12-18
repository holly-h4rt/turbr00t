package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zp1 extends v implements a51 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final zp1 f17434 = new v(p12.f11460);

    @Override // i.a51
    public final boolean isActive() {
        return true;
    }

    @Override // i.a51
    public final boolean isCancelled() {
        return false;
    }

    @Override // i.a51
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // i.a51
    /* renamed from: ۦۖۛ */
    public final x70 mo3327(mq0 mq0Var) {
        return aq1.f2815;
    }

    @Override // i.a51
    /* renamed from: ۦۖۢ */
    public final void mo3328(CancellationException cancellationException) {
    }

    @Override // i.a51
    /* renamed from: ۦۗۧ */
    public final CancellationException mo3329() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // i.a51
    /* renamed from: ۦۘۧ */
    public final x70 mo3330(boolean z, boolean z2, d31 d31Var) {
        return aq1.f2815;
    }

    @Override // i.a51
    /* renamed from: ۦۘ۬ */
    public final dq mo3331(i51 i51Var) {
        return aq1.f2815;
    }
}
