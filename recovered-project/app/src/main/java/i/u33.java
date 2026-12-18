package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u33 implements xm {
    @Override // i.xm
    public final void cancel() {
    }

    @Override // i.xm
    public final w52 execute() {
        throw new IOException("Canceled");
    }

    @Override // i.xm
    public final boolean isCanceled() {
        return true;
    }
}
