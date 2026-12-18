package i;

import java.util.concurrent.ThreadFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ue3 implements ThreadFactory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ boolean f14633;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ String f14634;

    public /* synthetic */ ue3(String str, boolean z) {
        this.f14634 = str;
        this.f14633 = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f14634);
        thread.setDaemon(this.f14633);
        return thread;
    }
}
