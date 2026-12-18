package i;

import android.os.Process;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j52 extends Thread {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f7603;

    public j52(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f7603 = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f7603);
        super.run();
    }
}
