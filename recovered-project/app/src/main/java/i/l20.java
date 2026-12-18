package i;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l20 implements ThreadFactory {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicInteger f8773 = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f8773.getAndIncrement());
        return thread;
    }
}
