package i;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class br2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3381 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ kr2 f3382;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f3383;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Runnable f3384;

    public /* synthetic */ br2(kr2 kr2Var, Runnable runnable, String str) {
        this.f3382 = kr2Var;
        this.f3384 = runnable;
        this.f3383 = str;
    }

    public /* synthetic */ br2(kr2 kr2Var, String str, Runnable runnable) {
        this.f3382 = kr2Var;
        this.f3383 = str;
        this.f3384 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3381;
        String str = this.f3383;
        Runnable runnable = this.f3384;
        kr2 kr2Var = this.f3382;
        if (i2 == 0) {
            kr2Var.m6625(runnable, str);
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = kr2Var.f8539;
        try {
            runnable.run();
        } finally {
            keySetView.remove(str);
        }
    }
}
