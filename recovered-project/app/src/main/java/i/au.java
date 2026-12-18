package i;

import java.util.concurrent.ThreadFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class au implements ThreadFactory {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ String f2846;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f2846);
        thread.setPriority(10);
        return thread;
    }
}
