package i;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pa implements eu {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11587;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f11588;

    public /* synthetic */ pa(AtomicBoolean atomicBoolean, int i2) {
        this.f11587 = i2;
        this.f11588 = atomicBoolean;
    }

    public pa(boolean z) {
        this.f11587 = 0;
        this.f11588 = new AtomicBoolean(z);
    }

    @Override // i.eu
    /* renamed from: ۦۖۨ */
    public void mo3540(Object obj) {
        int i2 = this.f11587;
        AtomicBoolean atomicBoolean = this.f11588;
        boolean isDone = ((Future) obj).isDone();
        if (i2 != 1) {
            if (isDone) {
                return;
            }
        } else if (isDone) {
            return;
        }
        atomicBoolean.set(false);
    }

    @Override // i.eu
    /* renamed from: ۦۖ۫ */
    public boolean mo5205() {
        return !this.f11588.get();
    }
}
