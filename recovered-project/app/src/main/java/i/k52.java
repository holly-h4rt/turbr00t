package i;

import java.util.concurrent.ThreadFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k52 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new j52(runnable);
    }
}
