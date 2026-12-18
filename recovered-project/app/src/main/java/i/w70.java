package i;

import java.util.concurrent.ScheduledFuture;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w70 implements x70 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ScheduledFuture f15588;

    public w70(ScheduledFuture scheduledFuture) {
        this.f15588 = scheduledFuture;
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f15588 + ']';
    }

    @Override // i.x70
    /* renamed from: ۦۖ۬ */
    public final void mo3544() {
        this.f15588.cancel(false);
    }
}
