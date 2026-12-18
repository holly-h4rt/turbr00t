package i;

import android.os.Handler;
import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j23 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Handler f7534 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final g23 f7535;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f7536;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f7537;

    public j23(g23 g23Var) {
        this.f7535 = g23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7537 = false;
        if (this.f7536) {
            return;
        }
        this.f7535.run();
    }
}
