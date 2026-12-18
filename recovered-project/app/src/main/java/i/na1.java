package i;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class na1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10159;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f10160;

    public /* synthetic */ na1(AtomicBoolean atomicBoolean, int i2) {
        this.f10159 = i2;
        this.f10160 = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10160.set(true);
    }
}
